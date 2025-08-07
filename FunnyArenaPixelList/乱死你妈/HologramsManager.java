package cn.cyanbukkit.funnyArenaPixelList;

import cn.cyanbukkit.funnyArenaPixelList.category.AlignmentCategory;
import cn.cyanbukkit.funnyArenaPixelList.category.Mode;
import cn.cyanbukkit.funnyArenaPixelList.category.TimeCategory;
import cn.cyanbukkit.funnyArenaPixelList.category.ViewCategory;
import cn.cyanbukkit.funnyArenaPixelList.database.CacheData;
import cn.cyanbukkit.funnyArenaPixelList.gui.Menu;
import cn.cyanbukkit.funnyArenaPixelList.utils.ColorUtil;
import cn.cyanbukkit.funnyArenaPixelList.utils.RankUtil;
import com.gmail.filoghost.holographicdisplays.api.Hologram;
import com.gmail.filoghost.holographicdisplays.api.HologramsAPI;
import com.gmail.filoghost.holographicdisplays.api.line.TextLine;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;

import java.util.Calendar;
import java.util.HashMap;
import java.util.UUID;

/**
 * 全息图管理器
 * 负责创建、更新和管理玩家的全息图显示
 * 包括击杀数、胜场数、等级和设置面板等全息图
 */
public class HologramsManager {
    private static final char COLOR_CODE = '§';

    /**
     * 创建玩家的全息图显示
     * 包括击杀榜、胜场榜、等级榜和设置面板
     *
     * @param player 目标玩家
     */
    public void createHolograms(Player player) {
        UUID uuid = player.getUniqueId();
        World world = getHologramWorld();

        createHologram(player, world, "kill", CacheData.KILLMAP, (h, p) -> updateKills(p, h));
        createHologram(player, world, "win", CacheData.WINMAP, (h, p) -> updateWins(p, h));
        createHologram(player, world, "level", CacheData.LEVELMAP, (h, p) -> updateLevels(p, h));
        createHologram(player, world, "toggle", CacheData.TOGGLEMAP, (h, p) -> updateToggle(p, h));
    }

    private World getHologramWorld() {
        String worldName = FunnyArenaPixelList.instance.getConfig().getString("Holograms.world");
        return worldName != null ? Bukkit.getWorld(worldName) : null;
    }

    private void createHologram(Player player, World world, String type, HashMap<Player, Hologram> hologramMap, 
                               java.util.function.BiConsumer<Hologram, Player> updateFunction) {
        Hologram hologram = initHologram(world, type, player);
        updateFunction.accept(hologram, player);
        hologramMap.put(player, hologram);
    }

    private Hologram initHologram(World world, String type, Player player) {
        double x = FunnyArenaPixelList.instance.getConfig().getDouble("Holograms.location." + type + ".x");
        double y = FunnyArenaPixelList.instance.getConfig().getDouble("Holograms.location." + type + ".y");
        double z = FunnyArenaPixelList.instance.getConfig().getDouble("Holograms.location." + type + ".z");
        Location location = new Location(world, x, y, z);

        Hologram hologram = HologramsAPI.createHologram(FunnyArenaPixelList.instance, location);
        hologram.getVisibilityManager().setVisibleByDefault(false);
        hologram.getVisibilityManager().showTo(player);
        return hologram;
    }

    public void removeHolograms(Player player) {
        removeHologram(player, CacheData.KILLMAP);
        removeHologram(player, CacheData.WINMAP);
        removeHologram(player, CacheData.LEVELMAP);
        removeHologram(player, CacheData.TOGGLEMAP);
    }

    private void removeHologram(Player player, HashMap<Player, Hologram> hologramMap) {
        Hologram hologram = hologramMap.get(player);
        if (hologram != null) {
            hologram.delete();
            hologramMap.remove(player);
        }
    }

    public void updateHolograms(Player player) {
        updateKills(player, CacheData.KILLMAP.get(player));
        updateWins(player, CacheData.WINMAP.get(player));
        updateLevels(player, CacheData.LEVELMAP.get(player));
        updateToggle(player, CacheData.TOGGLEMAP.get(player));
    }

    private void updateLeaderboard(Player player, Hologram hologram, String title, String subtitle, String placeHolder) {
        UUID uuid = player.getUniqueId();
        hologram.clearLines();

        appendFormattedLine(hologram, player, title, false);
        appendFormattedLine(hologram, player, subtitle, false);
        appendFormattedLine(hologram, player, "", false);

        boolean isCenter = AlignmentCategory.valueOf(FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "alignment")) == AlignmentCategory.CENTER;
        boolean isTop = ViewCategory.valueOf(FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "view")) == ViewCategory.TOP;

        if (isTop) {
            appendLeaderboardContent(player, hologram, placeHolder, isCenter);
        } else {
            hologram.appendTextLine(ColorUtil.color(PlaceholderAPI.setPlaceholders(player, "§c此类别暂未推出")));
        }

        appendFormattedLine(hologram, player, "", false);
    }

    private void appendLeaderboardContent(Player player, Hologram hologram, String placeHolder, boolean isCenter) {
        UUID uuid = player.getUniqueId();
        for (int i = 1; i <= 10; i++) {
            String line = formatLeaderboardLine(player, placeHolder, i, isCenter);
            onClick(hologram, line);
        }

        String playerLine = formatPlayerLine(player, placeHolder, isCenter);
        onClick(hologram, playerLine);
    }

    private String formatLeaderboardLine(Player player, String placeHolder, int position, boolean isCenter) {
        String template = "§e" + position + ". §7%ajlb_lb_" + placeHolder + "_" + position + "_alltime_color " + placeHolder + "_" + position + "_alltime_name% %s §e%ajlb_lb_" + placeHolder + "_" + position + "_alltime_value%";
        String separator = isCenter ? "§8-" : "%interval% §7'\"";
        String line = String.format(template, separator);
        String formatted = ColorUtil.color(PlaceholderAPI.setPlaceholders(player, line));
        return isCenter ? formatted : padStringToLength(formatted);
    }

    private String formatPlayerLine(Player player, String placeHolder, boolean isCenter) {
        UUID uuid = player.getUniqueId();
        String template = "§e%ajlb_position_" + placeHolder + "_alltime%. " + RankUtil.getPlayerRankColor(uuid) + "§n%player_name%§f %s §e%ajlb_value_" + placeHolder + "_alltime%";
        String separator = isCenter ? "§8-" : "%interval% §7'\"";
        String line = String.format(template, separator);
        String formatted = ColorUtil.color(PlaceholderAPI.setPlaceholders(player, line));
        return isCenter ? formatted : padStringToLength(formatted);
    }

    private void updateKills(Player player, Hologram hologram) {
        UUID uuid = player.getUniqueId();
        String mode = FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "mode");
        String time = FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "time");

        String title = "§b§l§n" + TimeCategory.valueOf(time).getDisplayName() + " 击杀数";
        String subtitle = "§7" + Mode.getByName(mode).getDisplayName();
        String placeHolder = Mode.getByName(mode).getPlaceHolderKill();

        updateLeaderboard(player, hologram, title, subtitle, placeHolder);
        updateTime(player, hologram, time);
    }

    private void updateWins(Player player, Hologram hologram) {
        UUID uuid = player.getUniqueId();
        String mode = FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "mode");
        String time = FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "time");

        String title = "§b§l§n" + TimeCategory.valueOf(time).getDisplayName() + " 胜场数";
        String subtitle = "§7" + Mode.getByName(mode).getDisplayName();
        String placeHolder = Mode.getByName(mode).getPlaceHolderWin();

        updateLeaderboard(player, hologram, title, subtitle, placeHolder);
        updateTime(player, hologram, time);
    }

    private void updateLevels(Player player, Hologram hologram) {
        String title = "§b§l§n起床战争等级";
        String subtitle = "§7所有模式";
        String placeHolder = "bw1058_player_level_raw";

        updateLeaderboard(player, hologram, title, subtitle, placeHolder);
        updateTime(player, hologram, String.valueOf(TimeCategory.LIFETIME));
    }

    private void updateToggle(Player player, Hologram hologram) {
        UUID uuid = player.getUniqueId();
        hologram.clearLines();

        appendFormattedLine(hologram, player, "§b§l§n排行榜设置", false);
        appendFormattedLine(hologram, player, "", false);

        appendSettingLine(hologram, player, "模式", Mode.getByName(FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "mode")).getDisplayName());
        appendFormattedLine(hologram, player, "", false);

        appendSettingLine(hologram, player, "时间", TimeCategory.valueOf(FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "time")).getDisplayName());
        appendFormattedLine(hologram, player, "", false);

        appendSettingLine(hologram, player, "视图", ViewCategory.valueOf(FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "view")).getDisplayName());
        appendFormattedLine(hologram, player, "", false);

        appendSettingLine(hologram, player, "玩家", "全部");
        appendFormattedLine(hologram, player, "", false);

        appendFormattedLine(hologram, player, "§6点击更改设置！", true);
    }

    private void appendSettingLine(Hologram hologram, Player player, String settingName, String value) {
        appendFormattedLine(hologram, player, "§7" + settingName + ": §a" + value, true);
    }

    private void appendFormattedLine(Hologram hologram, Player player, String text, boolean clickable) {
        String formattedText = ColorUtil.color(PlaceholderAPI.setPlaceholders(player, text));
        if (clickable) {
            onClick(hologram, formattedText);
        } else {
            hologram.appendTextLine(formattedText);
        }
    }

    private TextLine onClick(Hologram hologram, String text) {
        TextLine textLine = hologram.appendTextLine(text);
        textLine.setTouchHandler(player -> new Menu().openMenu(player));
        return textLine;
    }

    private void updateTime(Player player, Hologram hologram, String time) {
        TimeCategory timeCategory = TimeCategory.valueOf(time);
        String resetMessage = timeCategory == TimeCategory.LIFETIME ? 
            "§7永不重置" : 
            "§7" + calculateDaysUntilReset(Calendar.getInstance(), timeCategory) + " 天后重置";

        onClick(hologram, ColorUtil.color(PlaceholderAPI.setPlaceholders(player, resetMessage)));
        appendFormattedLine(hologram, player, "", false);
        onClick(hologram, ColorUtil.color(PlaceholderAPI.setPlaceholders(player, "§6点击更改设置！")));
    }

    private int calculateDaysUntilReset(Calendar calendar, TimeCategory timeCategory) {
        if (timeCategory == TimeCategory.MONTHLY) {
            return calendar.getActualMaximum(Calendar.DAY_OF_MONTH) - calendar.get(Calendar.DAY_OF_MONTH);
        } else if (timeCategory == TimeCategory.WEEKLY) {
            return calendar.getActualMaximum(Calendar.DAY_OF_WEEK) - calendar.get(Calendar.DAY_OF_WEEK);
        }
        return 0;
    }

    private static String padStringToLength(String inputString) {
        int currentLength = calculateVisibleLength(inputString);
        int targetLength = FunnyArenaPixelList.instance.getConfig().getInt("Holograms.targetLength");
        int paddingLength = targetLength - currentLength;

        if (paddingLength <= 0) {
            return inputString;
        }

        StringBuilder padding = new StringBuilder();
        for (int i = 0; i < paddingLength; i++) {
            padding.append(' ');
        }
        return inputString.replace("%interval%", padding.toString());
    }

    private static int calculateVisibleLength(String text) {
        boolean skipNextChar  = false;
        int     visibleLength = 0;

        for (char c : text.toCharArray()) {
            if (skipNextChar) {
                skipNextChar = false;
                continue;
            }

            if (c == COLOR_CODE) {
                skipNextChar = true;
                continue;
            }

            visibleLength++;
        }

        return visibleLength;
    }


}
