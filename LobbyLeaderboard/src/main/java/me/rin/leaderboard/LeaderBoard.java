package me.rin.leaderboard;

import com.comphenix.protocol.ProtocolLibrary;
import lombok.Getter;
import me.rin.leaderboard.gui.Menu;
import me.rin.leaderboard.listeners.PacketListener;
import me.rin.leaderboard.listeners.PlayerListener;
import me.rin.leaderboard.manager.PlayerManager;
import me.rin.leaderboard.utils.database.DataBase;
import me.rin.leaderboard.database.SQLInfo;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

//重写
public class LeaderBoard extends JavaPlugin {

    @Getter
    public static JavaPlugin instance;

    @Getter
    public static DataBase dataBase;
    @Getter
    public static PlayerManager playerManager;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();
        initMySQL();
        //hologramsManager = new HologramsManager();
        playerManager = new PlayerManager();

        ProtocolLibrary.getProtocolManager().addPacketListener(new PacketListener(this));

        Bukkit.getPluginManager().registerEvents(new PlayerListener(), this);
        Bukkit.getPluginManager().registerEvents(new Menu(), this);

        this.getServer().getMessenger().registerOutgoingPluginChannel(this, "BungeeCord");
    }

    @Override
    public void onDisable() {
    }

    private void initMySQL() {
        YamlConfiguration config = (YamlConfiguration) getConfig();
        dataBase = DataBase.create(
                config.getString("database.host"),
                config.getInt("database.port"),
                config.getString("database.database"),
                config.getString("database.username"),
                config.getString("database.password")
        );

        dataBase.createTables(SQLInfo.TABLE_LEADERBOARD, SQLInfo.KV_LEADERBOARD, null);
    }

}

