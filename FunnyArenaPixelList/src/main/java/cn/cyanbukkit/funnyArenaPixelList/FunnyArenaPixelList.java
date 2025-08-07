package cn.cyanbukkit.funnyArenaPixelList;

import cn.cyanbukkit.funnyArenaPixelList.holo.HologramsManager;
import cn.cyanbukkit.funnyArenaPixelList.utils.database.Events;
import cn.cyanbukkit.funnyArenaPixelList.utils.database.MySQLConnect;
import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.*;
import java.util.stream.Collectors;

@Getter
public final class FunnyArenaPixelList extends JavaPlugin {

    public static FunnyArenaPixelList instance;
    public        MySQLConnect        data;
    private       HologramsManager    hologramsManager;

    @Override
    public void onEnable() {
        // 初始化插件实例
        instance = this;
        saveDefaultConfig();
        data = new MySQLConnect();
        // 初始化全息图管理器和缓存数据
        hologramsManager = new HologramsManager();
        hologramsManager.init();
        // 监听
        getServer().getPluginManager().registerEvents(new Events(), this);
//        getServer().getPluginManager().registerEvents(new Menu(), this);
//        Mode.loadModes();
        getLogger().info("FunnyArenaPixelList 已加载");
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }


    /**
     * 最佳优先级 后者优先级 全息图
     * <p>
     * 扩写: 根据玩家与数字(值) 的排列组合的列表 HashMap<UUID, Integer>
     *     方法实现时 按值排列顺序最大数在第0位 然后返2回HashMap<UUID, Integer>
     */
    public HashMap<UUID, Integer>  sortPlayersByValue(HashMap<UUID, Integer> playerValues) {
        // 将HashMap转换为List，并根据Integer值进行排序
        List<Map.Entry<UUID, Integer>> sortedList = playerValues.entrySet()
                                                                .stream()
                                                                .sorted((entry1, entry2) -> entry2.getValue().compareTo(entry1.getValue()))
                                                                .collect(Collectors.toList());
        // 创建一个新的HashMap来存储排序后的结果
        LinkedHashMap<UUID, Integer> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<UUID, Integer> entry : sortedList) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }

        return sortedMap;
    }
    /**
     * 1.需求拆开
     * 2.逐个需求实现
     * 3.验证是否准确
     */
    /**
     * 全息: <优先值></>
     *
     */

}
