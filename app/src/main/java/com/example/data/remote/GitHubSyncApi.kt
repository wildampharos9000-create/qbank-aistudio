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

    @GET("repos/{owner}/{repo}/git/trees/{branch}")
    suspend fun getGitTree(
        @Path("owner") owner: String,
        @Path("repo") repo: String,
        @Path("branch", encoded = true) branch: String,
        @Query("recursive") recursive: Int = 1,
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
            .readTimeout(45, TimeUnit.SECONDS)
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
    ): Result<Unit> = runCatching {
        val auth = "Bearer $token"
        val getResp = service.getFile(owner = owner, repo = repo, path = path, auth = auth)
        val sha = when {
            getResp.isSuccessful -> getResp.body()?.sha
            getResp.code() == 404 -> null
            getResp.code() == 401 || getResp.code() == 403 ->
                throw IllegalStateException("GitHub token refused (${getResp.code()}). Check Contents: Read & Write permission.")
            else -> throw IllegalStateException("GitHub answered HTTP ${getResp.code()}.")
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
                branch = "main",
                sha = sha,
            ),
        )
        if (!putResp.isSuccessful) {
            if (putResp.code() == 403 || putResp.code() == 404) {
                throw IllegalStateException("Token cannot write to $owner/$repo (HTTP ${putResp.code()}).")
            }
            throw IllegalStateException("Upload failed (HTTP ${putResp.code()}).")
        }
    }

    suspend fun fetchGitTree(
        owner: String,
        repo: String,
        branch: String,
        token: String,
    ): Result<List<ContentUpdateEngine.RemoteTreeEntry>> = runCatching {
        val auth = token.trim().takeIf { it.isNotEmpty() }?.let { "Bearer $it" }
        val resp = service.getGitTree(
            owner = owner,
            repo = repo,
            branch = ContentUpdateEngine.encodePathSegments(branch),
            auth = auth,
        )
        if (!resp.isSuccessful) {
            throw IllegalStateException("GitHub tree request failed (HTTP ${resp.code()}).")
        }
        val nodes = resp.body()?.tree.orEmpty()
        nodes.mapNotNull { n ->
            val p = n.path ?: return@mapNotNull null
            val t = n.type ?: return@mapNotNull null
            val s = n.sha ?: return@mapNotNull null
            ContentUpdateEngine.RemoteTreeEntry(path = p, type = t, sha = s)
        }
    }

    suspend fun downloadRawFile(
        owner: String,
        repo: String,
        branch: String,
        path: String,
        token: String,
    ): Result<ByteArray> = runCatching {
        val auth = token.trim().takeIf { it.isNotEmpty() }?.let { "Bearer $it" }
        val encodedPath = ContentUpdateEngine.encodePathSegments(path)
        val resp = service.getRawFile(
            owner = owner,
            repo = repo,
            path = encodedPath,
            branch = branch,
            auth = auth,
        )
        if (!resp.isSuccessful) {
            throw IllegalStateException("Raw download failed (HTTP ${resp.code()}).")
        }
        val body = resp.body() ?: throw IllegalStateException("Empty response body.")
        body.use { it.bytes() }
    }
}
