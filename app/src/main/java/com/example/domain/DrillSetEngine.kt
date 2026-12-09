package com.example.domain

import kotlin.math.min
import kotlin.random.Random

/**
 * Pure Kotlin engine for custom drill sets (Phase 10c):
 * - Builds outline-ordered Board group › Subject › Topic (› Subtopic) picker options from
 *   drill packs and usable question-bank problem cards.
 * - Pools eligible items for a chosen [DrillTier] and set of topic IDs (adding bank cards
 *   only at [DrillTier.DIFFICULT]).
 * - Builds priority-weighted queues (missed → unseen → previously right, with +0.4 bank offset
 *   and random jitter) and handles Easy/Average repeat filling vs. Difficult/Exam no-repeat.
 */
object DrillSetEngine {

    const val MIN_COUNT = 5
    const val MAX_COUNT = 500

    data class PoolEntry(
        val statKey: String,
        val topicId: String,
        val topicTitle: String,
        val subject: String,
        val packId: String?,
        val item: DrillItemSpec,
        val isBank: Boolean,
        val bankCardId: String? = null,
    )

    data class DrillTopicOption(
        val id: String,
        val title: String,
        val subject: String,
        val boardGroup: String,
        val countsByTier: Map<DrillTier, Int>,
        val isBankOnly: Boolean = false,
        val parentTopicId: String? = null,
        val children: List<DrillTopicOption> = emptyList(),
    ) {
        fun countFor(tier: DrillTier): Int = countsByTier[tier] ?: 0
    }

    data class DrillSubjectGroup(
        val subject: String,
        val boardGroup: String,
        val topics: List<DrillTopicOption>,
    )

    data class DrillBoardGroup(
        val group: String,
        val subjects: List<DrillSubjectGroup>,
    )

    /** Topic id for drill bank topics, lesson packs, and bank card topics: `subject>topic`. */
    fun topicId(subject: String, topic: String): String =
        "${subject.trim()}>${topic.trim()}"

    /** Subtopic id for bank-only subtopics: `subject>topic>>subtopic`. */
    fun subtopicId(subject: String, topic: String, subtopic: String): String =
        "${subject.trim()}>${topic.trim()}>>${subtopic.trim()}"

    fun packTopicId(pack: DrillPack): String = topicId(pack.subject, pack.title)

    fun statKeyForDrillItem(itemId: String): String = itemId

    fun statKeyForBankCard(cardId: String): String = BankDrillItem.itemIdFor(cardId)

    /**
     * Effective tier of a drill pack item:
     * - Explicit [DrillItemSpec.tier] on topic bank items is always used as-is.
     * - Untiered numeric items in lesson/built-in packs map to [DrillTier.AVERAGE] so lesson packs
     *   remain usable in custom drill sets; untiered recall-only items are excluded.
     */
    fun effectiveTier(pack: DrillPack, item: DrillItemSpec): DrillTier? =
        item.tier ?: if (
            item.kind == DrillItemKind.NUMERIC &&
            (pack.kind == DrillPackKind.LESSON || pack.kind == DrillPackKind.BUILT_IN)
        ) {
            DrillTier.AVERAGE
        } else {
            null
        }

    /**
     * Builds the Board group › Subject › Topic (› Subtopic) picker tree ordered by
     * `topic_outline.md` through [Taxonomy.Outline].
     */
    fun buildTopicTree(
        packs: List<DrillPack>,
        bankCards: List<QuestionCard>,
        outline: Taxonomy.Outline,
    ): List<DrillBoardGroup> {
        val canonicalSubject = HashMap<String, String>()
        val canonicalTopic = HashMap<Pair<String, String>, String>()
        val canonicalSubtopic = HashMap<Triple<String, String, String>, String>()

        for (s in outline.subjects) {
            val sLow = s.name.lowercase()
            canonicalSubject[sLow] = s.name
            for (t in s.topics) {
                canonicalTopic[sLow to t.lowercase()] = t
            }
            for ((t, subs) in s.subtopicsByTopic) {
                for (st in subs) {
                    canonicalSubtopic[Triple(sLow, t.lowercase(), st.lowercase())] = st
                }
            }
        }

        // Track item statKeys per (topicId, tier) to avoid double-counting.
        class MutableTopicAccum(
            val id: String,
            val title: String,
            val subject: String,
            var boardGroup: String,
            var hasDrillPack: Boolean = false,
            val keysByTier: MutableMap<DrillTier, MutableSet<String>> = HashMap(),
            val subtopics: LinkedHashMap<String, MutableTopicAccum> = LinkedHashMap(),
        ) {
            fun addKey(tier: DrillTier, key: String) {
                keysByTier.getOrPut(tier) { HashSet() }.add(key)
            }
        }

        val topicsById = LinkedHashMap<String, MutableTopicAccum>()
        val subjectToGroup = HashMap<String, String>()

        fun resolveGroup(subject: String, fallbackGroup: String): String {
            outline.groupForSubject(subject)?.let { return it }
            val g = fallbackGroup.trim().uppercase()
            return when {
                g in Taxonomy.BOARD_GROUPS -> g
                g.isNotEmpty() -> g
                else -> "OTHER"
            }
        }

        fun ensureTopic(
            rawSubject: String,
            rawTopic: String,
            fallbackGroup: String,
            fromPack: Boolean,
        ): MutableTopicAccum? {
            val sTrim = rawSubject.trim()
            val tTrim = rawTopic.trim()
            if (sTrim.isEmpty() || tTrim.isEmpty()) return null
            val subj = canonicalSubject.getOrPut(sTrim.lowercase()) { sTrim }
            val top = canonicalTopic.getOrPut(subj.lowercase() to tTrim.lowercase()) { tTrim }
            val tid = topicId(subj, top)
            val grp = subjectToGroup.getOrPut(subj) { resolveGroup(subj, fallbackGroup) }
            val acc = topicsById.getOrPut(tid) {
                MutableTopicAccum(id = tid, title = top, subject = subj, boardGroup = grp)
            }
            if (fromPack) acc.hasDrillPack = true
            return acc
        }

        for (pack in packs) {
            if (pack.kind == DrillPackKind.BANK) continue
            val acc = ensureTopic(pack.subject, pack.title, pack.boardGroup, fromPack = true) ?: continue
            for (item in pack.items) {
                val tier = effectiveTier(pack, item) ?: continue
                acc.addKey(tier, statKeyForDrillItem(item.id))
            }
        }

        for (card in bankCards) {
            if (!BankDrillItem.isUsable(card)) continue
            val acc = ensureTopic(card.subjectArea, card.topic, card.group, fromPack = false) ?: continue
            val sk = statKeyForBankCard(card.id)
            acc.addKey(DrillTier.DIFFICULT, sk)
            val subRaw = card.subtopic.trim()
            if (subRaw.isNotEmpty()) {
                val sub = canonicalSubtopic.getOrPut(
                    Triple(acc.subject.lowercase(), acc.title.lowercase(), subRaw.lowercase()),
                ) { subRaw }
                val sid = subtopicId(acc.subject, acc.title, sub)
                val subAcc = acc.subtopics.getOrPut(sid) {
                    MutableTopicAccum(
                        id = sid,
                        title = sub,
                        subject = acc.subject,
                        boardGroup = acc.boardGroup,
                        hasDrillPack = false,
                    )
                }
                subAcc.addKey(DrillTier.DIFFICULT, sk)
            }
        }

        val byGroupSubject = LinkedHashMap<String, LinkedHashMap<String, MutableList<DrillTopicOption>>>()

        for (acc in topicsById.values) {
            val sLow = acc.subject.lowercase()
            val tLow = acc.title.lowercase()
            val stOrd = outline.subtopicOrder[sLow to tLow].orEmpty()
            val childOptions = acc.subtopics.values
                .map { sub ->
                    DrillTopicOption(
                        id = sub.id,
                        title = sub.title,
                        subject = sub.subject,
                        boardGroup = sub.boardGroup,
                        countsByTier = sub.keysByTier.mapValues { it.value.size },
                        isBankOnly = true,
                        parentTopicId = acc.id,
                    )
                }
                .sortedWith(
                    compareBy<DrillTopicOption> { stOrd[it.title.lowercase()] ?: Int.MAX_VALUE }
                        .thenBy { it.title.lowercase() },
                )

            val counts = acc.keysByTier.mapValues { it.value.size }
            if (counts.values.sum() == 0 && childOptions.isEmpty()) continue

            val opt = DrillTopicOption(
                id = acc.id,
                title = acc.title,
                subject = acc.subject,
                boardGroup = acc.boardGroup,
                countsByTier = counts,
                isBankOnly = !acc.hasDrillPack,
                children = childOptions,
            )
            byGroupSubject
                .getOrPut(acc.boardGroup) { LinkedHashMap() }
                .getOrPut(acc.subject) { mutableListOf() }
                .add(opt)
        }

        val orderedGroups = buildList {
            for (g in Taxonomy.BOARD_GROUPS) {
                if (g in byGroupSubject) add(g)
            }
            byGroupSubject.keys.filter { it !in Taxonomy.BOARD_GROUPS }.sorted().forEach { add(it) }
        }

        return orderedGroups.map { grp ->
            val subjMap = byGroupSubject[grp].orEmpty()
            val orderedSubjects = subjMap.keys.sortedWith(
                compareBy<String> { outline.subjectPosition[it.lowercase()] ?: Int.MAX_VALUE }
                    .thenBy { it.lowercase() },
            )
            val subjectGroups = orderedSubjects.map { subj ->
                val tOrd = outline.topicOrder[subj.lowercase()].orEmpty()
                val sortedTopics = subjMap[subj].orEmpty().sortedWith(
                    compareBy<DrillTopicOption> { tOrd[it.title.lowercase()] ?: Int.MAX_VALUE }
                        .thenBy { it.title.lowercase() },
                )
                DrillSubjectGroup(subject = subj, boardGroup = grp, topics = sortedTopics)
            }
            DrillBoardGroup(group = grp, subjects = subjectGroups)
        }
    }

    /**
     * Collects all deduplicated [PoolEntry] items matching [topicIds] at [tier].
     * - Drill pack items are included only when their tier equals [tier].
     * - Question-bank problem cards join ONLY at [DrillTier.DIFFICULT].
     */
    fun pool(
        topicIds: Collection<String>,
        tier: DrillTier,
        packs: List<DrillPack>,
        bankCards: List<QuestionCard>,
    ): List<PoolEntry> {
        if (topicIds.isEmpty()) return emptyList()
        val chosenLower = topicIds.mapTo(HashSet()) { it.trim().lowercase() }
        val seenKeys = HashSet<String>()
        val out = mutableListOf<PoolEntry>()

        for (pack in packs) {
            if (pack.kind == DrillPackKind.BANK) continue
            val tid = packTopicId(pack)
            if (tid.lowercase() !in chosenLower) continue
            for (item in pack.items) {
                if (effectiveTier(pack, item) != tier) continue
                val sk = statKeyForDrillItem(item.id)
                if (seenKeys.add(sk)) {
                    out.add(
                        PoolEntry(
                            statKey = sk,
                            topicId = tid,
                            topicTitle = pack.title,
                            subject = pack.subject,
                            packId = pack.id,
                            item = item,
                            isBank = false,
                        ),
                    )
                }
            }
        }

        if (tier == DrillTier.DIFFICULT) {
            for (card in bankCards) {
                if (!BankDrillItem.isUsable(card)) continue
                val subj = card.subjectArea.trim()
                val top = card.topic.trim()
                if (subj.isEmpty() || top.isEmpty()) continue
                val tid = topicId(subj, top)
                val sub = card.subtopic.trim()
                val sid = if (sub.isNotEmpty()) subtopicId(subj, top, sub) else null
                val matchesTopic = tid.lowercase() in chosenLower
                val matchesSub = sid != null && sid.lowercase() in chosenLower
                if (!matchesTopic && !matchesSub) continue
                val sk = statKeyForBankCard(card.id)
                if (seenKeys.add(sk)) {
                    out.add(
                        PoolEntry(
                            statKey = sk,
                            topicId = if (matchesSub && !matchesTopic) sid!! else tid,
                            topicTitle = if (matchesSub && !matchesTopic) sub else top,
                            subject = subj,
                            packId = null,
                            item = BankDrillItem.toDrillItem(card),
                            isBank = true,
                            bankCardId = card.id,
                        ),
                    )
                }
            }
        }

        return out
    }

    /**
     * Orders [pool] by priority weight and returns up to [count] entries:
     * - Missed last time (`lastOk == false`): base weight `0.0`
     * - Never seen (`seen == 0` or missing): base weight `1.0`
     * - Previously right (`lastOk == true`): base weight `2.0 + min(right, 5) * 0.2`
     * - Bank cards add `+0.4` so fresh-number drill items come first.
     * - Random jitter `[0.0, 0.9)` varies order across rounds (deterministic for a given [random]).
     *
     * At [DrillTier.EASY] and [DrillTier.AVERAGE], if [pool] is smaller than [count], entries are
     * repeated (drawn with fresh numbers when instantiated) to reach [count].
     * At [DrillTier.DIFFICULT] and [DrillTier.EXAM], items are never repeated.
     */
    fun buildQueue(
        pool: List<PoolEntry>,
        stats: Map<String, DrillItemStat>,
        tier: DrillTier,
        count: Int,
        random: Random = Random.Default,
    ): List<PoolEntry> {
        if (pool.isEmpty() || count <= 0) return emptyList()
        val targetCount = count.coerceIn(1, MAX_COUNT)

        val weighted = pool.map { entry ->
            val st = stats[entry.statKey]
            val base = when {
                st == null || st.seen <= 0 -> 1.0
                !st.lastOk -> 0.0
                else -> 2.0 + min(st.right, 5) * 0.2
            }
            val bankOffset = if (entry.isBank) 0.4 else 0.0
            val jitter = random.nextDouble() * 0.9
            entry to (base + bankOffset + jitter)
        }.sortedBy { it.second }

        val queue = weighted.take(targetCount).map { it.first }.toMutableList()

        val canRepeat = tier == DrillTier.EASY || tier == DrillTier.AVERAGE
        if (canRepeat && queue.size < targetCount) {
            val repeatable = pool.filter { it.item.vars.isNotEmpty() }.ifEmpty { pool }
            while (queue.size < targetCount) {
                val batch = repeatable.shuffled(random)
                val need = targetCount - queue.size
                queue.addAll(batch.take(need))
            }
        }
        return queue
    }

    /** Removes subtopic IDs whose parent topic ID is already picked. */
    fun cleanTopicIds(selectedIds: Collection<String>): List<String> {
        val distinct = selectedIds.map { it.trim() }.filter { it.isNotEmpty() }.distinct()
        val setLower = distinct.mapTo(HashSet()) { it.lowercase() }
        return distinct.filter { id ->
            val subIdx = id.indexOf(">>")
            if (subIdx < 0) true
            else id.substring(0, subIdx).lowercase() !in setLower
        }
    }

    /** Friendly auto-name when the user leaves the set name blank. */
    fun autoName(topicIds: List<String>, tier: DrillTier): String {
        val titles = topicIds.map { id ->
            when {
                ">>" in id -> id.substringAfter(">>")
                ">" in id -> id.substringAfter(">")
                else -> id
            }
        }.filter { it.isNotBlank() }
        val base = when {
            titles.isEmpty() -> "Custom Drill Set"
            titles.size <= 2 -> titles.joinToString(", ")
            else -> "${titles.take(2).joinToString(", ")} +${titles.size - 2}"
        }
        return "$base · ${tier.label}"
    }

    /** Formats seconds as `m:ss` (used for the Difficult/Exam timer and summary screen). */
    fun formatElapsed(seconds: Int): String {
        val clamped = seconds.coerceAtLeast(0)
        val m = clamped / 60
        val s = clamped % 60
        return "%d:%02d".format(m, s)
    }

    /**
     * Collects deduplicated `(name, tex)` formulas from packs associated with any missed items.
     */
    fun missedFormulas(
        missedPackIds: Collection<String>,
        packsById: Map<String, DrillPack>,
    ): List<Pair<String, String>> {
        val seen = LinkedHashSet<Pair<String, String>>()
        for (pid in missedPackIds) {
            val pack = packsById[pid] ?: continue
            for (f in pack.formulas) {
                if (f.first.isNotBlank() || f.second.isNotBlank()) {
                    seen.add(f)
                }
            }
        }
        return seen.toList()
    }
}
