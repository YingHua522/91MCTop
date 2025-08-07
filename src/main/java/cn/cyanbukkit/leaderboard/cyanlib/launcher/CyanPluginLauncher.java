package cn.cyanbukkit.leaderboard.cyanlib.launcher;

import cn.cyanbukkit.leaderboard.LeaderBoardManager;
import cn.cyanbukkit.leaderboard.command.MyCommand;
import cn.cyanbukkit.leaderboard.cyanlib.inventory.SmartInvsPlugin;
import cn.cyanbukkit.leaderboard.cyanlib.loader.KotlinBootstrap;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.SimpleCommandMap;
import org.bukkit.plugin.java.JavaPlugin;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * 嵌套框架
 */

public class CyanPluginLauncher extends JavaPlugin {

    public static CyanPluginLauncher cyanPlugin;
    public static List<Command>      commands = new ArrayList<>();

    public CyanPluginLauncher() {
        cyanPlugin = this;
        KotlinBootstrap.init();
        JavaHandle.getJavaVersionToDownloadHikaricp();
    }


    @Override
    public void onLoad() {
    }


    @Override
    public void onEnable() {
        new SmartInvsPlugin().onEnable(this); // 写GUI必要的加载入口
        new MyCommand("test").register();
        LeaderBoardManager.INSTANCE.onEnable();
    }

    public void pluginCommand() {
        Command thisPluginAllCommand = new Command("cyanbukkit") {
            @Override
            public boolean execute(CommandSender sender, String commandLabel, String[] args) {
                sender.sendMessage("§8该插件有插件");
                commands.forEach(command -> {
                    sender.sendMessage("§8" + command.getName() + "§8: " + command.getDescription());
                });
                return true;
            }
        };
        Class<?> pluginManagerClass = getServer().getPluginManager().getClass();
        try {
            Field field = pluginManagerClass.getDeclaredField("commandMap");
            field.setAccessible(true);
            SimpleCommandMap commandMap = (SimpleCommandMap) field.get(getServer().getPluginManager());
            commandMap.register(getName(), thisPluginAllCommand);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onDisable() {

    }



}