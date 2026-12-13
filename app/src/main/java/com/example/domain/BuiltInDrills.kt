package com.example.domain

/**
 * Built-in drill packs registry.
 * Intentionally empty so the app ships as a clean, content-free structure ready for user-imported drills.
 */
object BuiltInDrills {
    val packs: List<DrillPack> = emptyList()

    fun byId(id: String): DrillPack? = packs.firstOrNull { it.id == id }
}
