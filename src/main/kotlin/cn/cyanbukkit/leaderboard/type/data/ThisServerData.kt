package cn.cyanbukkit.leaderboard.type.data

import org.bukkit.Location

enum class ShowType{
    RANGER,
    GROUP
}

val hologramData = mutableMapOf<String, HologramData>()


data class HologramData(
    val type : ShowType,
    val display : String?,
    val title : String,
    val placeholder : String?,
    val location : Location,
    val group : MutableMap<String, GroupData> = mutableMapOf()
)


data class GroupData (
    val display : String,
    val placeholder : String
)