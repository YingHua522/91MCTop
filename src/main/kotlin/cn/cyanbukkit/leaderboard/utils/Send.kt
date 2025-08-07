package cn.cyanbukkit.leaderboard.utils

import cn.cyanbukkit.leaderboard.LeaderBoardManager
import cn.cyanbukkit.leaderboard.cyanlib.Holographic
import cn.cyanbukkit.leaderboard.type.TimeCategory
import cn.cyanbukkit.leaderboard.type.data.ShowType.GROUP
import cn.cyanbukkit.leaderboard.type.data.ShowType.RANGER
import cn.cyanbukkit.leaderboard.type.data.hologramData
import cn.cyanbukkit.leaderboard.utils.MySQlConnect.players
import me.clip.placeholderapi.PlaceholderAPI
import org.bukkit.ChatColor
import org.bukkit.entity.Player

val selectRange = mutableMapOf<Player, IntRange>()

/**
 * 发送全息
 */
fun spawnHologramForThisPlayer(p: Player) {
    for ((hologramName , data) in hologramData) {
        val holo = Holographic(data.location)
        when (data.type) {
            RANGER -> {
                holo.addLine("§b§n生涯 ${data.title}")
                holo.addLine("§7 ${data.display}")
                selectRange[p] = (1..10)
                (1..10).forEach { i ->
                    holo.addLine(p.linkTopPlaceholder(data.placeholder!!, TimeCategory.LIFETIME, i))
                }
                holo.addLine("§7永不重置")
                holo.addLine("§6点击更改设置")
                holo.display(p)
            }
            GROUP -> {
                holo.addLine("§b§n生涯 ${data.title}")
                data.group.forEach { (key, value) -> // 获取都有什么组然后在数据库找到与这个温和的
                    val playerSetting = players[p]!!.find { it.hologramInfo == "${LeaderBoardManager.serverName}-${key}" }
                    if (playerSetting != null) {
                        val mode = TimeCategory.getByValue(playerSetting.time)
                        holo.addLine("§7${value.display}")
                        (1..10).forEach { i ->
                            holo.addLine(p.linkTopPlaceholder(value.placeholder, mode!!, i))
                        }

                        return
                    } else {
                    }
                }
            }
        }
    }
}


/**
 * 拼接变量
 */
fun Player.linkTopPlaceholder(placeholder: String, time: TimeCategory, num: Int) : String {
    return PlaceholderAPI.setPlaceholders(this, "§e${num}.§7%ajlb_lb_${placeholder}_${num}_${time.placeHolder}_color%" +
            "%ajlb_lb_${placeholder}_${num}_${time.placeHolder}_name%" +
            " §8- §e%ajlb_lb_${placeholder}_${num}_${time.placeHolder}_value%")
}
fun Player.linkTopPlaceholderWithInterval(placeholder: String, time: TimeCategory, num: Int, interval: String) : String {
    return PlaceholderAPI.setPlaceholders(this, "§e${num}.§7%ajlb_lb_${placeholder}_${num}_${time.placeHolder}_color%" +
            "%ajlb_lb_${placeholder}_${num}_${time.placeHolder}_name%" +
            " $interval §7&e%ajlb_lb_${placeholder}_${num}_${time.placeHolder}_value%")
}
fun Player.linkTopPlaceholderWithStringConcat(modePlaceHolder: String, timePlaceHolder: TimeCategory, i: Int) : String {
    return PlaceholderAPI.setPlaceholders(this, "§e$i. §7%ajlb_lb_${modePlaceHolder}_${i}_${timePlaceHolder.placeHolder}_color%" +
            "%ajlb_lb_${modePlaceHolder}_${i}_${timePlaceHolder.placeHolder}_name% §8- §e%ajlb_lb_${modePlaceHolder}_${i}_${timePlaceHolder.placeHolder}_value%")
}
fun Player.linkTopPlaceholderSimplified(mode: String, time: TimeCategory, index: Int): String {
    return PlaceholderAPI.setPlaceholders(this, "§e${index}.§7%ajlb_lb_${mode}_${index}_${time.placeHolder}_color%%ajlb_lb_${mode}_${index}_${time.placeHolder}_name% §8- §e%ajlb_lb_${mode}_${index}_${time.placeHolder}_value%")
}



fun Player.linkRankPlaceholder(mode: String, time: String, uuid: String): String {
    return PlaceholderAPI.setPlaceholders(this,
        ChatColor.translateAlternateColorCodes('&',
        "&e%ajlb_position_${mode}_${time}%. ${RankUtil.getPlayerRankColor(uuid)}&n%player_name% &8- &e%ajlb_value_${mode}_${time}%"
    ))
}
