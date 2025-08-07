package cn.cyanbukkit.leaderboard.utils

import net.luckperms.api.LuckPermsProvider
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import java.util.*

object RankUtil {
    private val luckPerms = LuckPermsProvider.get()

    fun getPlayerRank(name: String): String? {
        return Bukkit.getPlayer(name)?.let { player ->
            luckPerms.userManager.getUser(player.uniqueId)?.cachedData?.metaData?.prefix
        }
    }

    fun getPlayerRank(uuid: UUID): String? {
        return luckPerms.userManager.getUser(uuid)?.cachedData?.metaData?.prefix
    }

    fun getPlayerSuffix(name: String): String? {
        return Bukkit.getPlayer(name)?.let { player ->
            luckPerms.userManager.getUser(player.uniqueId)?.cachedData?.metaData?.suffix
        }
    }

    fun getPlayerSuffix(uuid: UUID): String? {
        return luckPerms.userManager.getUser(uuid)?.cachedData?.metaData?.suffix
    }

    fun getPlayerRankColor(name: String): String {
        return getPlayerRank(name)?.take(2) ?: "&f"
    }

    fun getPlayerRankColor(uuid: UUID): String {
        return getPlayerRank(uuid)?.take(2) ?: "&f"
    }

    fun getPlayerName(name: String): String = name

    fun getPlayerColoredName(name: String): String {
        val prefix = getPlayerRank(name)
        return if (prefix != null && "&7".equals(prefix, ignoreCase = true)) {
            "$prefix$prefix"
        } else {
            "$prefix $prefix"
        }
    }

    fun getPlayerColoredName(uuid: UUID): String {
        val prefix = getPlayerRank(uuid)
        return if (prefix != null && "&7".equals(prefix, ignoreCase = true)) {
            "$prefix$prefix"
        } else {
            "$prefix $prefix"
        }
    }

    fun getPlayerRealColoredName(name: String): String {
        val prefix = getPlayerRank(name)
        return "$prefix $prefix"
    }

    fun getPlayerRealColoredName(uuid: UUID): String {
        val prefix = getPlayerRank(uuid)
        return "$prefix $prefix"
    }

    fun isPlayerNicked(uuid: UUID): Boolean {
        return getPlayerRealColoredName(uuid).equals(getPlayerColoredName(uuid), ignoreCase = true)
    }

    fun isPlayerNicked(name: String): Boolean {
        return getPlayerRealColoredName(name).equals(getPlayerColoredName(name), ignoreCase = true)
    }

    fun isPlayerNicked(player: Player): Boolean {
        return isPlayerNicked(player.uniqueId)
    }
}
