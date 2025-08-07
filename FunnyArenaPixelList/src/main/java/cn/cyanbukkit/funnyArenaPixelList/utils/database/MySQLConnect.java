package cn.cyanbukkit.funnyArenaPixelList.utils.database;

import cn.cyanbukkit.funnyArenaPixelList.FunnyArenaPixelList;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

@SuppressWarnings("ALL")
public class MySQLConnect {
    private final HikariDataSource dataSource;

    public MySQLConnect() {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://" + 
            FunnyArenaPixelList.instance.getConfig().getString("database.host") + ":" +
            FunnyArenaPixelList.instance.getConfig().getInt("database.port") + "/" +
            FunnyArenaPixelList.instance.getConfig().getString("database.database"));
        config.setUsername(FunnyArenaPixelList.instance.getConfig().getString("database.username"));
        config.setPassword(FunnyArenaPixelList.instance.getConfig().getString("database.password"));
        config.setMaximumPoolSize(10);
        config.setMinimumIdle(5);
        config.setIdleTimeout(300000);
        config.setConnectionTimeout(10000);
        config.setAutoCommit(true);
        
        dataSource = new HikariDataSource(config);
        
        // 初始化表结构
        initTable();
    }

    private void initTable() {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS leaderboards (\n"
                + "                uuid VARCHAR(36) PRIMARY KEY,\n"
                + "                name VARCHAR(255),\n"
                + "                mode VARCHAR(255),\n"
                + "                time VARCHAR(255),\n"
                + "                view VARCHAR(255),\n"
                + "                players VARCHAR(255),\n"
                + "                alignment VARCHAR(255)\n"
                + "            )";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(createTableSQL)) {
            stmt.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void savePlayerData(UUID playerUUID, String player, String mode, String time, String view, String players, String alignment) {
        // 检查是否已存在
        if (getPlayerData(playerUUID, "uuid") != null) {
            return;
        }

        String sql = "INSERT INTO leaderboards (uuid, name, mode, time, view, players, alignment) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, playerUUID.toString());
            stmt.setString(2, player);
            stmt.setString(3, mode);
            stmt.setString(4, time);
            stmt.setString(5, view);
            stmt.setString(6, players);
            stmt.setString(7, alignment);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePlayerData(UUID playerUUID, String type, String data) {
        if (getPlayerData(playerUUID, "uuid") == null) {
            return;
        }

        String sql = "UPDATE leaderboards SET " + type + " = ? WHERE uuid = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, data);
            stmt.setString(2, playerUUID.toString());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public String getPlayerData(UUID playerUUID, String type) {
        String sql = "SELECT " + type + " FROM leaderboards WHERE uuid = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, playerUUID.toString());
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString(type);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void close() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
        }
    }
}