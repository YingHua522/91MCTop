package cn.cyanbukkit.leaderboard.utils

import cn.cyanbukkit.leaderboard.cyanlib.launcher.CyanPluginLauncher.cyanPlugin
import cn.cyanbukkit.leaderboard.type.data.PlayerSQLData
import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.bukkit.entity.Player
import java.sql.Connection

/**
 * 该数据库表有两个键值唯一键值
 */
object MySQlConnect {

    lateinit var mySQLDataBase : HikariDataSource
    val players = mutableMapOf<Player, MutableList<PlayerSQLData>>()

    fun getPlayerData(uuid: String): List<PlayerSQLData> {
        mySQLDataBase.connection.use { conn ->
            val stmt = conn.prepareStatement("SELECT * FROM leader_top WHERE uuid = ?")
            stmt.setString(1, uuid)
            val rs = stmt.executeQuery()
            
            val result = mutableListOf<PlayerSQLData>()
            while (rs.next()) {
                result.add(PlayerSQLData(
                    rs.getString("hologramInfo"),
                    rs.getString("hologramCategory"),
                    rs.getString("time"),
                    rs.getString("view"),
                    rs.getString("arg"),
                    rs.getString("players")
                ))
            }
            return result
        }
    }

    /**
     * 设置玩家设置的时间
     */
    fun setPlayerTime(uuid: String, hologramInfo: String, time: String) {
        mySQLDataBase.connection.use { conn ->
            val checkStmt = conn.prepareStatement("SELECT COUNT(*) FROM leader_top WHERE uuid = ? AND hologramInfo = ?")
            checkStmt.setString(1, uuid)
            checkStmt.setString(2, hologramInfo)
            val rs = checkStmt.executeQuery()
            rs.next()
            if (rs.getInt(1) == 0) {
                conn.init(uuid, hologramInfo)
            }
            val stmt = conn.prepareStatement("UPDATE leader_top SET time = ? WHERE uuid = ? AND hologramInfo = ?")
            stmt.setString(1, time)
            stmt.setString(2, uuid)
            stmt.setString(3, hologramInfo)
            stmt.executeUpdate()
        }
    }

    /**
     * 设置玩家设置的视图距离
     */
    fun setPlayerView(uuid: String, hologramInfo: String, view: String) {
        mySQLDataBase.connection.use { conn ->
            val checkStmt = conn.prepareStatement("SELECT COUNT(*) FROM leader_top WHERE uuid = ? AND hologramInfo = ?")
            checkStmt.setString(1, uuid)
            checkStmt.setString(2, hologramInfo)
            val rs = checkStmt.executeQuery()
            rs.next()
            if (rs.getInt(1) == 0) {
                conn.init(uuid, hologramInfo)
            }
            val stmt = conn.prepareStatement("UPDATE leader_top SET view = ? WHERE uuid = ? AND hologramInfo = ?")
            stmt.setString(1, view)
            stmt.setString(2, uuid)
            stmt.setString(3, hologramInfo)
            stmt.executeUpdate()
        }
    }

    /**
     * 设置玩家设置的玩家数量
     */
    fun setPlayerPlayers(uuid: String, hologramInfo: String, players: String) {
        mySQLDataBase.connection.use { conn ->
            val checkStmt = conn.prepareStatement("SELECT COUNT(*) FROM leader_top WHERE uuid = ? AND hologramInfo = ?")
            checkStmt.setString(1, uuid)
            checkStmt.setString(2, hologramInfo)
            val rs = checkStmt.executeQuery()
            rs.next()
            if (rs.getInt(1) == 0) {
                conn.init(uuid, hologramInfo)
            }
            val stmt = conn.prepareStatement("UPDATE leader_top SET players = ? WHERE uuid = ? AND hologramInfo = ?")
            stmt.setString(1, players)
            stmt.setString(2, uuid)
            stmt.setString(3, hologramInfo)
            stmt.executeUpdate()
        }
    }

    /**
     * 设置玩家设置的参数
     * @param uuid 玩家UUID
     * @param hologramInfo 全息信息
     * @param arg 玩家设置的参数
     * @param players 玩家设置的玩家数量
     */
    fun setPlayerArg(uuid: String, hologramInfo: String, arg: String, players: String) {
        mySQLDataBase.connection.use { conn ->
            val checkStmt = conn.prepareStatement("SELECT COUNT(*) FROM leader_top WHERE uuid = ? AND hologramInfo = ?")
            checkStmt.setString(1, uuid)
            checkStmt.setString(2, hologramInfo)
            val rs = checkStmt.executeQuery()
            rs.next()
            if (rs.getInt(1) == 0) {
                conn.init(uuid, hologramInfo)
            }
            val stmt = conn.prepareStatement("UPDATE leader_top SET arg = ? WHERE uuid = ? AND hologramInfo = ?")
            stmt.setString(1, arg)
            stmt.setString(2, uuid)
            stmt.setString(3, hologramInfo)
            stmt.executeUpdate()
        }
    }


    /**
     * 设置玩家设置的全息类别
     * @param uuid 玩家UUID
     * @param hologramInfo 全息信息
     * @param hologramCategory 全息类别
     */
    fun setPlayerHologramCategory(uuid: String, hologramInfo: String, hologramCategory: String) {
        mySQLDataBase.connection.use { conn ->
            val checkStmt = conn.prepareStatement("SELECT COUNT(*) FROM leader_top WHERE uuid = ? AND hologramInfo = ?")
            checkStmt.setString(1, uuid)
            checkStmt.setString(2, hologramInfo)
            val rs = checkStmt.executeQuery()
            rs.next()
            if (rs.getInt(1) == 0) {
                conn.init(uuid, hologramInfo)
            }
            val stmt = conn.prepareStatement("UPDATE leader_top SET hologramCategory = ? WHERE uuid = ? AND hologramInfo = ?")
            stmt.setString(1, hologramCategory)
            stmt.setString(2, uuid)
            stmt.setString(3, hologramInfo)
            stmt.executeUpdate()
        }
    }

    fun Connection.init(uuid: String, hologramInfo: String) {
        val stmt = this.prepareStatement("INSERT INTO leader_top (uuid, hologramInfo, hologramCategory, time, view, arg, players)  VALUES  (?, ?, ?, ?, ?, ?, ?);")
        stmt.setString(1, uuid)
        stmt.setString(2, hologramInfo)
        stmt.setString(3, "1")
        stmt.setString(4, "LIFETIME")
        stmt.setString(5, "TOP")
        stmt.setString(6, "CENTER")
        stmt.execute()
    }
    

    fun load() {
        val hikConfig = HikariConfig().apply {
            this.driverClassName = cyanPlugin.config.getString("MySQL.driver")
            this.jdbcUrl = cyanPlugin.config.getString("MySQL.url")
            this.username = cyanPlugin.config.getString("MySQL.username")
            this.password = cyanPlugin.config.getString("MySQL.password")
        }
        mySQLDataBase = HikariDataSource(hikConfig)
        mySQLDataBase.connection.use {
            // 创建leaderhead表
            val leaderheadPrep = it.prepareStatement("""
                CREATE TABLE IF NOT EXISTS leaderhead (
                    uuid VARCHAR(36) NOT NULL COMMENT 'UUID标识',
                    hologramInfo VARCHAR(255) NOT NULL PRIMARY KEY COMMENT '全息信息，唯一主键',
                    hologramCategory VARCHAR(255) COMMENT '全息类别',
                    time VARCHAR(50) COMMENT '时间',
                    view VARCHAR(255) COMMENT '视图',
                    arg TEXT COMMENT '参数',
                    players TEXT COMMENT '玩家信息'
                ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='排行榜头数据表';
            """.trimIndent())
            leaderheadPrep.execute()
        }
    }


}