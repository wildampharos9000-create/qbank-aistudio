package com.example.data.remote

import android.util.Base64
import com.example.domain.ContentUpdateEngine
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query
import retrofit2.http.Streaming
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import java.util.concurrent.TimeUnit

@JsonClass(generateAdapter = true)
data class GitHubContentGetResponse(
    val sha: String? = null,
)

@JsonClass(generateAdapter = true)
data class GitHubContentPutRequest(
    val message: String,
    val content: String,
    val branch: String = "main",
    val sha: String? = null,
)

@JsonClass(generateAdapter = true)
data class GitHubTreeNodeDto(
    val path: String? = null,
    val type: String? = null,
    val sha: String? = null,
)

@JsonClass(generateAdapter = true)
data class GitHubTreeResponse(
    val tree: List<GitHubTreeNodeDto>? = null,
    val truncated: Boolean? = null,
)

data class GitHubTreeFetch(
    val entries: List<ContentUpdateEngine.RemoteTreeEntry>,
    val truncated: Boolean,
)

class GitHubHttpException(
    val code: Int,
    override val message: String,
) : IllegalStateException(message)

interface GitHubContentsService {
    @GET("repos/{owner}/{repo}/contents/{path}")
    suspend fun getFile(
        @Path("owner") owner: String,
        @Path("repo") repo: String,
        @Path("path", encoded = true) path: String,
        @Query("ref") branch: String = "main",
        @Header("Authorization") auth: String,
        @Header("Accept") accept: String = "application/vnd.github+json",
        @Header("X-GitHub-Api-Version") apiVersion: String = "2022-11-28",
    ): Response<GitHubContentGetResponse>

    @PUT("repos/{owner}/{repo}/contents/{path}")
    suspend fun putFile(
        @Path("owner") owner: String,
        @Path("repo") repo: String,
        @Path("path", encoded = true) path: String,
        @Header("Authorization") auth: String,
        @Header("Accept") accept: String = "application/vnd.github+json",
        @Header("X-GitHub-Api-Version") apiVersion: String = "2022-11-28",
        @Body body: GitHubContentPutRequest,
    ): Response<Unit>

    @GET("repos/{owner}/{repo}/git/trees/{treeSha}")
    suspend fun getGitTree(
        @Path("owner") owner: String,
        @Path("repo") repo: String,
        @Path("treeSha", encoded = true) treeSha: String,
        @Query("recursive") recursive: Int? = null,
        @Header("Authorization") auth: String?,
        @Header("Accept") accept: String = "application/vnd.github+json",
        @Header("X-GitHub-Api-Version") apiVersion: String = "2022-11-28",
    ): Response<GitHubTreeResponse>

    @Streaming
    @GET("repos/{owner}/{repo}/contents/{path}")
    suspend fun getRawFile(
        @Path("owner") owner: String,
        @Path("repo") repo: String,
        @Path("path", encoded = true) path: String,
        @Query("ref") branch: String = "main",
        @Header("Authorization") auth: String?,
        @Header("Accept") accept: String = "application/vnd.github.raw",
        @Header("X-GitHub-Api-Version") apiVersion: String = "2022-11-28",
    ): Response<ResponseBody>
}

class GitHubSyncClient {
    private val service: GitHubContentsService by lazy {
        val client = OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
        val moshi = Moshi.Builder()
            .addLast(KotlinJsonAdapterFactory())
            .build()
        Retrofit.Builder()
            .baseUrl("https://api.github.com/")
            .client(client)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(GitHubContentsService::class.java)
    }

    suspend fun uploadJsonFile(
        owner: String,
        repo: String,
        token: String,
        path: String,
        jsonText: String,
        commitMessage: String,
        branch: String = "main",
    ): Result<Unit> = runCatching {
        val auth = "Bearer ${token.trim()}"
        val cleanBranch = branch.trim().ifEmpty { "main" }
        val getResp = service.getFile(
            owner = owner,
            repo = repo,
            path = path,
            branch = cleanBranch,
            auth = auth,
        )
        val sha = when {
            getResp.isSuccessful -> getResp.body()?.sha
            getResp.code() == 404 -> null
            getResp.code() == 401 || getResp.code() == 403 ->
                throw GitHubHttpException(
                    getResp.code(),
                    "GitHub token refused (${getResp.code()}). Check Contents: Read & Write permission.",
                )
            else -> throw GitHubHttpException(getResp.code(), "GitHub answered HTTP ${getResp.code()}.")
        }
        val b64 = Base64.encodeToString(jsonText.toByteArray(Charsets.UTF_8), Base64.NO_WRAP)
        val putResp = service.putFile(
            owner = owner,
            repo = repo,
            path = path,
            auth = auth,
            body = GitHubContentPutRequest(
                message = commitMessage,
                content = b64,
                branch = cleanBranch,
                sha = sha,
            ),
        )
        if (!putResp.isSuccessful) {
            if (putResp.code() == 403 || putResp.code() == 404) {
                throw GitHubHttpException(
                    putResp.code(),
                    "Token cannot write to $owner/$repo (HTTP ${putResp.code()}).",
                )
            }
            throw GitHubHttpException(putResp.code(), "Upload failed (HTTP ${putResp.code()}).")
        }
    }.mapFriendlyError(hasToken = token.isNotBlank())

    /**
     * Fetches a Git tree by branch name or tree SHA. Pass `recursive = false` for a fast,
     * non-truncated directory listing of immediate children, or `recursive = true` for a subtree.
     */
    suspend fun fetchGitTreeNode(
        owner: String,
        repo: String,
        treeRef: String,
        token: String,
        recursive: Boolean = false,
    ): Result<GitHubTreeFetch> = runCatching {
        val cleanToken = token.trim()
        val auth = cleanToken.takeIf { it.isNotEmpty() }?.let { "Bearer $it" }
        val resp = service.getGitTree(
            owner = owner,
            repo = repo,
            treeSha = ContentUpdateEngine.encodePathSegments(treeRef),
            recursive = if (recursive) 1 else null,
            auth = auth,
        )
        if (!resp.isSuccessful) {
            throw buildReadError(resp, owner, repo, cleanToken.isNotEmpty())
        }
        val body = resp.body()
        val nodes = body?.tree.orEmpty().mapNotNull { n ->
            val p = n.path ?: return@mapNotNull null
            val t = n.type ?: return@mapNotNull null
            val s = n.sha ?: return@mapNotNull null
            ContentUpdateEngine.RemoteTreeEntry(path = p, type = t, sha = s)
        }
        GitHubTreeFetch(entries = nodes, truncated = body?.truncated == true)
    }.mapFriendlyError(hasToken = token.isNotBlank())

    /**
     * Walks a subtree completely, automatically recursing into child directories if GitHub
     * ever marks a large subtree as `truncated = true`.
     */
    suspend fun fetchFullSubtree(
        owner: String,
        repo: String,
        treeSha: String,
        pathPrefix: String,
        token: String,
    ): Result<List<ContentUpdateEngine.RemoteTreeEntry>> = runCatching {
        val prefix = pathPrefix.trim('/').let { if (it.isEmpty()) "" else "$it/" }
        val recursiveFetch = fetchGitTreeNode(
            owner = owner,
            repo = repo,
            treeRef = treeSha,
            token = token,
            recursive = true,
        ).getOrThrow()

        if (!recursiveFetch.truncated) {
            return@runCatching recursiveFetch.entries.map { entry ->
                entry.copy(path = prefix + entry.path)
            }
        }

        // Fallback if GitHub truncated a huge subtree: walk child trees level-by-level.
        val direct = fetchGitTreeNode(
            owner = owner,
            repo = repo,
            treeRef = treeSha,
            token = token,
            recursive = false,
        ).getOrThrow()
        val collected = ArrayList<ContentUpdateEngine.RemoteTreeEntry>(direct.entries.size)
        for (child in direct.entries) {
            val fullPath = prefix + child.path
            if (child.type == "blob") {
                collected.add(child.copy(path = fullPath))
            } else if (child.type == "tree" && !child.path.startsWith(".")) {
                val sub = fetchFullSubtree(
                    owner = owner,
                    repo = repo,
                    treeSha = child.sha,
                    pathPrefix = fullPath,
                    token = token,
                ).getOrThrow()
                collected.addAll(sub)
            }
        }
        collected
    }

    suspend fun fetchGitTree(
        owner: String,
        repo: String,
        branch: String,
        token: String,
    ): Result<List<ContentUpdateEngine.RemoteTreeEntry>> =
        fetchGitTreeNode(owner, repo, branch, token, recursive = true).map { it.entries }

    suspend fun downloadRawFile(
        owner: String,
        repo: String,
        branch: String,
        path: String,
        token: String,
    ): Result<ByteArray> = runCatching {
        val cleanToken = token.trim()
        val auth = cleanToken.takeIf { it.isNotEmpty() }?.let { "Bearer $it" }
        val encodedPath = ContentUpdateEngine.encodePathSegments(path)
        val resp = service.getRawFile(
            owner = owner,
            repo = repo,
            path = encodedPath,
            branch = branch,
            auth = auth,
        )
        if (!resp.isSuccessful) {
            throw buildReadError(resp, owner, repo, cleanToken.isNotEmpty())
        }
        val body = resp.body() ?: throw IllegalStateException("Empty response body.")
        body.use { it.bytes() }
    }.mapFriendlyError(hasToken = token.isNotBlank())

    private fun buildReadError(
        resp: Response<*>,
        owner: String,
        repo: String,
        hasToken: Boolean,
    ): GitHubHttpException {
        val code = resp.code()
        val remaining = resp.headers()["X-RateLimit-Remaining"]
        val msg = when (code) {
            401 -> "GitHub token was rejected (401). Check your access token."
            403 -> if (remaining == "0") {
                if (hasToken) {
                    "GitHub API rate limit reached (403). Please wait a few minutes and try again."
                } else {
                    "GitHub rate limit reached (403). Add a read-only GitHub token to download more files."
                }
            } else {
                "GitHub denied access (403). Make sure your token has Contents: Read-only access to $owner/$repo."
            }
            404 -> if (hasToken) {
                "Could not find $owner/$repo or that branch (404). Check the name and token permissions."
            } else {
                "Could not find $owner/$repo (404). If the repo is private, add a read-only GitHub token."
            }
            else -> "GitHub answered HTTP $code. Try again."
        }
        return GitHubHttpException(code, msg)
    }

    private fun <T> Result<T>.mapFriendlyError(hasToken: Boolean): Result<T> {
        val ex = exceptionOrNull() ?: return this
        if (ex is GitHubHttpException) return this
        val friendly = when (ex) {
            is UnknownHostException -> "No internet connection. Check your network and try again."
            is SocketTimeoutException -> "GitHub timed out. Check your connection and try again."
            is IOException -> "Network error while talking to GitHub. Try again."
            else -> ex.message?.takeIf { it.isNotBlank() }
                ?: if (hasToken) "GitHub request failed. Try again." else "GitHub request failed (add a token for private repos)."
        }
        return Result.failure(IllegalStateException(friendly, ex))
    }
}
