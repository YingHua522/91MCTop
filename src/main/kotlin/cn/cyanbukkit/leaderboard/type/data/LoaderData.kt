package cn.cyanbukkit.leaderboard.type.data

import cn.cyanbukkit.leaderboard.cyanlib.launcher.CyanPluginLauncher.cyanPlugin
import org.bukkit.Bukkit
import org.bukkit.Location

object LoaderData {

    fun load() {
        hologramData.clear()
        val conf = cyanPlugin.config.getConfigurationSection("LeaderType")
        val listKey = conf.getKeys(false)
        listKey.forEach { key ->
            val data = conf.getConfigurationSection(key)
            val showType = data.getString("ShowType")
            when (showType) {
                "RANGER" -> {
                    hologramData[key] = HologramData(
                        ShowType.RANGER,
                        data.getString("Display"),
                        data.getString("Title"),
                        data.getString("Placeholder"),
                        data.getString("Location").toLocation()
                    )
                    Bukkit.getConsoleSender().sendMessage("§a加载范围排行榜展示")
                }
                "GROUP" -> {
                    val group = data.getConfigurationSection("group")
                    val groupList = mutableMapOf<String, GroupData>()
                    group.getKeys(false).forEach { g ->
                        val configSec =  group.getConfigurationSection(g)
                        groupList[g] = GroupData(
                            configSec.getString("Display"),
                            configSec.getString("Placeholder")
                        )
                    }
                    hologramData[key] = HologramData(
                        ShowType.GROUP,
                        null,
                        data.getString("Title"),
                        null,
                        data.getString("Location").toLocation(),
                        groupList
                    )
                    Bukkit.getConsoleSender().sendMessage("§a加载分类排行榜展示")
                }
            }
        }
    }

    fun String.toLocation() : Location {
        val dp = this.split(",")
        return Location(
            Bukkit.getWorld(dp[0]),
            dp[1].toDouble(),
            dp[2].toDouble(),
            dp[3].toDouble(),
            dp[4].toFloat(),
            dp[5].toFloat()
        )
    }


    fun Location.toStrings() : String {
        return "${this.world.name},${this.x},${this.y}.${this.z}"
    }

}