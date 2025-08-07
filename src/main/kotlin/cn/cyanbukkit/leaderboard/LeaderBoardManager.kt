package cn.cyanbukkit.leaderboard

import cn.cyanbukkit.leaderboard.cyanlib.launcher.CyanPluginLauncher.cyanPlugin
import cn.cyanbukkit.leaderboard.listener.LeaderListener
import cn.cyanbukkit.leaderboard.listener.PacketListener
import cn.cyanbukkit.leaderboard.type.TimeCategory
import cn.cyanbukkit.leaderboard.type.data.LoaderData
import cn.cyanbukkit.leaderboard.utils.MySQlConnect
import com.comphenix.protocol.ProtocolLibrary
import me.clip.placeholderapi.PlaceholderAPI
import org.bukkit.Bukkit
import org.bukkit.entity.Player

/**
 * 副主类 但是会管理 一些简易的Utils 字符拼接 变量拼接等本插件的最基本的东西
 */
object LeaderBoardManager {



    fun onEnable() {
        cyanPlugin.saveDefaultConfig()
        // 创建监听
        LoaderData.load()
        MySQlConnect.load()
        ProtocolLibrary.getProtocolManager().addPacketListener(PacketListener)
        Bukkit.getPluginManager().registerEvents(LeaderListener, cyanPlugin)
    }


    val serverName = cyanPlugin.config.getString("ServerName")!!



}