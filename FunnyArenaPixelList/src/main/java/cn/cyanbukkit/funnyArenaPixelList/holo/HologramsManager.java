package cn.cyanbukkit.funnyArenaPixelList.holo;

import cn.cyanbukkit.funnyArenaPixelList.FunnyArenaPixelList;
import cn.cyanbukkit.funnyArenaPixelList.utils.CC;
import cn.cyanbukkit.funnyArenaPixelList.utils.RankUtil;
import cn.cyanbukkit.funnyArenaPixelList.utils.database.PlayerCache;
import lombok.AllArgsConstructor;
import me.clip.placeholderapi.PlaceholderAPI;
import me.filoghost.holographicdisplays.api.placeholder.Placeholder;

import com.gmail.filoghost.holographicdisplays.api.Hologram;
import com.gmail.filoghost.holographicdisplays.api.HologramsAPI;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashMap;
import java.util.UUID;

public class HologramsManager {
    // 这个意思是将已经配置文件读至缓存
    public static HashMap<String, HologramData> typeLocation = new HashMap<>();
    //初始化加载
    public void init() {
        ConfigurationSection options = FunnyArenaPixelList.instance.getConfig().getConfigurationSection("papiType");
        for (String key : options.getKeys(false)) {
            ConfigurationSection option = options.getConfigurationSection(key);
            int id = option.getInt("id");
            String displayName = option.getString("display_name");
            String placeholder = option.getString("mainPapi");
            Location loc = new Location(Bukkit.getWorld(option.getString("location.world")),
                                        option.getDouble("location..x"),
                                        option.getDouble("location..y"),
                                        option.getDouble("location..z")
            );
            typeLocation.put(key, new HologramData(id, displayName, placeholder, loc));
        }
        //
    }
     // 给玩家发送固定的全息先将全息创至缓存
    public void createHolograms(Player player) {
        HashMap<String, Hologram> sets = new HashMap<>();
        for (HologramData data : typeLocation.values()) {
            Hologram holo = HologramsAPI.createHologram(FunnyArenaPixelList.instance, data.getLocation());
            holo.getVisibilityManager().setVisibleByDefault(false);
            holo.getVisibilityManager().showTo(player);
            sets.put(data.getDisplayName(), holo);
            // 生成14边空行
            for (int i = 0; i < 14; i++) {
                holo.insertTextLine(i, "§8§m-------------------------");
            }
        }
        PlayerCache.holoData.put(player.getUniqueId(), new PlayerHologramData(sets,  TimeCategory.getByName(FunnyArenaPixelList.instance.getData().getPlayerData(player.getUniqueId(), "time"))));
        // 更新
        new HologramUpdateTask(player).runTaskTimer(FunnyArenaPixelList.instance, 0, 20);
    }

    public static String formatListLine(String placeholder, int index, Player p, TimeCategory category) {
        return PlaceholderAPI.setPlaceholders(p, "§e"+index+ ". §7%ajlb_lb_"+placeholder+"_"+index+"_"+category.getEnglishName()+"_color%" +
                "%ajlb_lb_"+placeholder+"_"+index+"_"+category.getEnglishName()+"_name% - " +
                "%ajlb_lb_"+placeholder+"_"+index+"_"+category.getEnglishName()+"_value%" );
    }


    public static String formatPlayerLine(String placeHolder, Player player, boolean isCenter) {
        UUID uuid = player.getUniqueId();
        String template = "§e%ajlb_position_" + placeHolder + "_alltime%. "
                + RankUtil.getPlayerRankColor(uuid) + "§n%player_name%§f %s §e%ajlb_value_" + placeHolder + "_alltime%";
        String separator = isCenter ? "§8-" : "%interval% §7'\"";
        String line = String.format(template, separator);
        return CC.papiTr(line, player);
    }

    /**
     * 移除玩家的所有Hologram
     * @param player
     */
    public void removeHolograms(Player player) {
        UUID               uuid         = player.getUniqueId();
        PlayerHologramData hologramData = PlayerCache.holoData.get(uuid);
        // 移除世界实体
        hologramData.getHologramMap().forEach((key, value) -> {
            value.delete();
        });
        PlayerCache.holoData.remove(uuid);
    }

    @AllArgsConstructor
    public static class HologramUpdateTask extends BukkitRunnable {

        public Player player;

        @Override
        public void run() {
            PlayerHologramData playerHologramData = PlayerCache.holoData.get(player.getUniqueId());
            typeLocation.forEach((key, value) -> {
                Hologram holo = PlayerCache.holoData.get(player.getUniqueId()).getHologramMap().get(key);
                if (holo != null) {
                    holo.insertTextLine(1, "§e§l" + value.getDisplayName() + "§7" + playerHologramData.getTimeMode().getChineseName() );
                    holo.insertTextLine(2, "§8§m-------------------------");
                    for (int i = 0; i < 10; i++) {
                        holo.insertTextLine(3 + i,
                                            formatListLine(key, i + 1, player, playerHologramData.getTimeMode()));
                    }
                    holo.insertTextLine(13, "§8§m-------------------------");
                    holo.insertTextLine(14, formatPlayerLine(key, player, true));
                }
            });
        }
    }

}
