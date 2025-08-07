package cn.cyanbukkit.leaderboard.cyanlib.holo;

import java.util.Calendar;
import java.util.Objects;
import java.util.UUID;

import cn.cyanbukkit.leaderboard.cyanlib.chat.CC;
import cn.cyanbukkit.leaderboard.cyanlib.holo.mode.BedWarsCategory;
import cn.cyanbukkit.leaderboard.cyanlib.launcher.CyanPluginLauncher;
import cn.cyanbukkit.leaderboard.type.AlignmentCategory;
import cn.cyanbukkit.leaderboard.type.TimeCategory;
import cn.cyanbukkit.leaderboard.type.ViewCategory;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class HologramsManager {

    public void createHolograms(Player player) {
        UUID uuid = player.getUniqueId();

        String KillworldName = CyanPluginLauncher.cyanPlugin.getConfig().getString("Holograms.world");
        double Killx = CyanPluginLauncher.cyanPlugin.getConfig().getDouble("Holograms.location.kill.x");
        double Killy = CyanPluginLauncher.cyanPlugin.getConfig().getDouble("Holograms.location.kill.y");
        double Killz = CyanPluginLauncher.cyanPlugin.getConfig().getDouble("Holograms.location.kill.z");
        World Killworld = Bukkit.getWorld(KillworldName);
        Location Killlocation = new Location(Killworld, Killx, Killy, Killz);
        Hologram Killhologram = HologramsAPI.createHologram((Plugin) LeaderBoard.getInstance(), Killlocation);
        Killhologram.getVisibilityManager().setVisibleByDefault(false);
        Killhologram.getVisibilityManager().showTo(player);
        updateKills(player, Killhologram, SQLTool.get(uuid, "mode"), SQLTool.get(uuid, "time"));
        CacheData.KILLMAP.put(player, Killhologram);

        String WinworldName = CyanPluginLauncher.cyanPlugin.getConfig().getString("Holograms.world");
        double Winx = CyanPluginLauncher.cyanPlugin.getConfig().getDouble("Holograms.location.win.x");
        double Winy = CyanPluginLauncher.cyanPlugin.getConfig().getDouble("Holograms.location.win.y");
        double Winz = CyanPluginLauncher.cyanPlugin.getConfig().getDouble("Holograms.location.win.z");
        World Winworld = Bukkit.getWorld(WinworldName);
        Location Winlocation = new Location(Winworld, Winx, Winy, Winz);
        Hologram Winhologram = HologramsAPI.createHologram((Plugin) LeaderBoard.getInstance(), Winlocation);
        Winhologram.getVisibilityManager().setVisibleByDefault(false);
        Winhologram.getVisibilityManager().showTo(player);
        updateWins(player, Winhologram, SQLTool.get(uuid, "mode"), SQLTool.get(uuid, "time"));
        CacheData.WINMAP.put(player, Winhologram);

        String LevelworldName = CyanPluginLauncher.cyanPlugin.getConfig().getString("Holograms.world");
        double Levelx = CyanPluginLauncher.cyanPlugin.getConfig().getDouble("Holograms.location.level.x");
        double Levely = CyanPluginLauncher.cyanPlugin.getConfig().getDouble("Holograms.location.level.y");
        double Levelz = CyanPluginLauncher.cyanPlugin.getConfig().getDouble("Holograms.location.level.z");
        World Levelworld = Bukkit.getWorld(LevelworldName);
        Location Levellocation = new Location(Levelworld, Levelx, Levely, Levelz);
        Hologram Levelhologram = HologramsAPI.createHologram(CyanPluginLauncher.cyanPlugin, Levellocation);
        Levelhologram.getVisibilityManager().setVisibleByDefault(false);
        Levelhologram.getVisibilityManager().showTo(player);
        updateLevels(player, Levelhologram);
        CacheData.LEVELMAP.put(player, Levelhologram);

        String ToggleworldName = CyanPluginLauncher.cyanPlugin.getConfig().getString("Holograms.world");
        double Togglex = CyanPluginLauncher.cyanPlugin.getConfig().getDouble("Holograms.location.toggle.x");
        double Toggley = CyanPluginLauncher.cyanPlugin.getConfig().getDouble("Holograms.location.toggle.y");
        double Togglez = CyanPluginLauncher.cyanPlugin.getConfig().getDouble("Holograms.location.toggle.z");
        World Toggleworld = Bukkit.getWorld(ToggleworldName);
        Location Togglelocation = new Location(Toggleworld, Togglex, Toggley, Togglez);
        Hologram Togglehologram = HologramsAPI.createHologram((Plugin) CyanPluginLauncher.cyanPlugin, Togglelocation);
        Togglehologram.getVisibilityManager().setVisibleByDefault(false);
        Togglehologram.getVisibilityManager().showTo(player);
        updateToggle(player, Togglehologram);
        CacheData.TOGGLEMAP.put(player, Togglehologram);

    }

    public void removeHolgrams(Player player) {
        CacheData.KILLMAP.get(player).delete();
        CacheData.KILLMAP.remove(player);
        CacheData.WINMAP.get(player).delete();
        CacheData.WINMAP.remove(player);
        CacheData.LEVELMAP.get(player).delete();
        CacheData.LEVELMAP.remove(player);
        CacheData.TOGGLEMAP.get(player).delete();
        CacheData.TOGGLEMAP.remove(player);
    }

    public void updateHolograms(Player player) {
        UUID uuid = player.getUniqueId();
        updateKills(player, CacheData.KILLMAP.get(player), SQLTool.get(uuid, "mode"), SQLTool.get(uuid, "time"));
        updateWins(player, CacheData.WINMAP.get(player), SQLTool.get(uuid, "mode"), SQLTool.get(uuid, "time"));
        updateLevels(player, CacheData.LEVELMAP.get(player));
        updateToggle(player, CacheData.TOGGLEMAP.get(player));
    }

    public void updateKills(Player player, Hologram hologram, String mode, String time) {
        UUID uuid = player.getUniqueId();
        hologram.clearLines();
        hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("&b&l&n" + TimeCategory.valueOf(time).getDisplayName() + " 击杀数")));
        hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("&7" + (mode.equals("KitBattle") ? "KitBattle" : BedWarsCategory.valueOf(mode).getDisplayName()))));
        hologram.appendTextLine("");
        String ModePlaceHolder = mode.equals("KitBattle") ? "kitbattle" : BedWarsCategory.valueOf(mode).getPlaceHolderKill();
        String TimePlaceHolder = TimeCategory.valueOf(time).getPlaceHolder();
        if (AlignmentCategory.valueOf(SQLTool.get(uuid, "alignment")) == AlignmentCategory.CENTER) {
            if (ViewCategory.valueOf(SQLTool.get(uuid, "view")) == ViewCategory.TOP) {
                for (int i = 1; i <= 10; i++)
                    onClick(hologram, PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% &8- &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%")));
                onClick(hologram, PlaceholderAPI.setPlaceholders(player, CC.translate("&e%ajlb_position_" + ModePlaceHolder + "_alltime%. " + RankUtil.getPlayerRankColor(uuid) + "&n%player_name% &8- &e%ajlb_value_" + ModePlaceHolder + "_alltime%")));
            } else {
                hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("&c此类别暂未推出")));
            }
        } else if (ViewCategory.valueOf(SQLTool.get(uuid, "view")) == ViewCategory.TOP) {
            for (int i = 1; i <= 10; i++) {
                String output = padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_alltime_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_alltime_name% %interval% &7'\" &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_alltime_value%")));
                onClick(hologram, output);
            }
            onClick(hologram, padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e%ajlb_position_" + ModePlaceHolder + "_alltime%. " + RankUtil.getPlayerRankColor(uuid) + "&n%player_name%&f %interval% &7'\" &e%ajlb_value_" + ModePlaceHolder + "_alltime%"))));
        } else {
            hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("&c此类别暂未推出")));
        }
        hologram.appendTextLine("");
        updateTime(player, hologram, time);
    }

    public void updateWins(Player player, Hologram hologram, String mode, String time) {
        UUID uuid = player.getUniqueId();
        hologram.clearLines();
        hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("&b&l&n" + TimeCategory.valueOf(time).getDisplayName() + " 胜场数")));
        hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("&7" + (mode.equals("KitBattle") ? "KitBattle" : BedWarsCategory.valueOf(mode).getDisplayName()))));
        hologram.appendTextLine("");
        String ModePlaceHolder = BedWarsCategory.valueOf(mode).getPlaceHolderWin();
        String TimePlaceHolder = TimeCategory.valueOf(time).getPlaceHolder();
        if (AlignmentCategory.valueOf(SQLTool.get(uuid, "alignment")) == AlignmentCategory.CENTER) {
            if (ViewCategory.valueOf(SQLTool.get(uuid, "view")) == ViewCategory.TOP) {
                for (int i = 1; i <= 10; i++)
                    onClick(hologram, PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% &8- &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%")));
                onClick(hologram, PlaceholderAPI.setPlaceholders(player, CC.translate("&e%ajlb_position_" + ModePlaceHolder + "_alltime%. " + RankUtil.getPlayerRankColor(uuid) + "&n%player_name% &8- &e%ajlb_value_" + ModePlaceHolder + "_alltime%")));
            } else {
                hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("&c此类别暂未推出")));
            }
        } else if (ViewCategory.valueOf(SQLTool.get(uuid, "view")) == ViewCategory.TOP) {
            for (int i = 1; i <= 10; i++) {
                String output = padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_alltime_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_alltime_name% %interval% &7'\" &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_alltime_value%")));
                onClick(hologram, output);
            }
            onClick(hologram, padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e%ajlb_position_" + ModePlaceHolder + "_alltime%. " + RankUtil.getPlayerRankColor(uuid) + "&n%player_name%&f %interval% &7'\" &e%ajlb_value_" + ModePlaceHolder + "_alltime%"))));
        } else {
            hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("&c此类别暂未推出")));
        }
        hologram.appendTextLine("");
        updateTime(player, hologram, time);
    }

    public void updateLevels(Player player, Hologram hologram) {
        UUID uuid = player.getUniqueId();
        hologram.clearLines();
        hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("&b&l&n起床战争等级")));
        hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("&7所有模式")));
        hologram.appendTextLine("");
        if (AlignmentCategory.valueOf(SQLTool.get(uuid, "alignment")) == AlignmentCategory.CENTER) {
            if (ViewCategory.valueOf(SQLTool.get(uuid, "view")) == ViewCategory.TOP) {
                for (int i = 1; i <= 10; i++) {
                    onClick(hologram, PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_bw1058_player_level_raw_" + i + "_alltime_color%%ajlb_lb_bw1058_player_level_raw_" + i + "_alltime_name% &8- &e%ajlb_lb_bw1058_player_level_raw_" + i + "_alltime_value%")));
                }
                onClick(hologram, PlaceholderAPI.setPlaceholders(player, CC.translate("&e%ajlb_position_bw1058_player_level_raw_alltime%. " + RankUtil.getPlayerRankColor(uuid) + "&n%player_name%&f &8- &e%ajlb_value_bw1058_player_level_raw_alltime%")));
            } else {
                hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("&c此类别暂未推出")));
            }
        } else {
            if (ViewCategory.valueOf(SQLTool.get(uuid, "view")) == ViewCategory.TOP) {
                for (int i = 1; i <= 10; i++) {
                    String output = padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_bw1058_player_level_raw_" + i + "_alltime_color%%ajlb_lb_bw1058_player_level_raw_" + i + "_alltime_name% %interval% &7'\" &e%ajlb_lb_bw1058_player_level_raw_" + i + "_alltime_value%")));
                    onClick(hologram, output);
                }
                onClick(hologram, padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e%ajlb_position_bw1058_player_level_raw_alltime%. " + RankUtil.getPlayerRankColor(uuid) + "&n%player_name%&f %interval% &7'\" &e%ajlb_value_bw1058_player_level_raw_alltime%"))));
            } else {
                hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("&c此类别暂未推出")));
            }
        }
        hologram.appendTextLine("");
        updateTime(player, hologram, String.valueOf(TimeCategory.LIFETIME));
    }

    public void updateToggle(Player player, Hologram hologram) {
        UUID uuid = player.getUniqueId();
        hologram.clearLines();
        hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("&b&l&n排行榜设置")));
        hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("")));
        onClick(hologram, PlaceholderAPI.setPlaceholders(player, CC.translate("&7模式: &a" + BedWarsCategory.valueOf(SQLTool.get(uuid, "mode")).getDisplayName())));
        hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("")));
        onClick(hologram, PlaceholderAPI.setPlaceholders(player, CC.translate("&7时间: &a" + TimeCategory.valueOf(SQLTool.get(uuid, "time")).getDisplayName())));
        hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("")));
        onClick(hologram, PlaceholderAPI.setPlaceholders(player, CC.translate("&7视图: &a" + ViewCategory.valueOf(SQLTool.get(uuid, "view")).getDisplayName())));
        hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("")));
        onClick(hologram, PlaceholderAPI.setPlaceholders(player, CC.translate("&7玩家: &a全部")));
        hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("")));
        onClick(hologram, PlaceholderAPI.setPlaceholders(player, CC.translate("&6点击更改设置！")));
    }

    public void updateTime(Player player, Hologram hologram, String time) {
        Calendar calendar = Calendar.getInstance();
        int currentDayOfWeek = calendar.get(7);
        int currentDayOfMonth = calendar.get(5);
        int maximumDayOfWeek = calendar.getActualMaximum(7);
        int maximumDayOfMonth = calendar.getActualMaximum(5);
        int WeeklyResetDayBeforeNow = maximumDayOfWeek - currentDayOfWeek;
        int MonthlyResetDayBeforeNow = maximumDayOfMonth - currentDayOfMonth;
        int hours = calendar.get(10);
        int minutes = calendar.get(12);
        if (Objects.equals(TimeCategory.valueOf(time), TimeCategory.LIFETIME)) {
            onClick(hologram, PlaceholderAPI.setPlaceholders(player, CC.translate("&7永不重置")));
            hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("")));
            onClick(hologram, PlaceholderAPI.setPlaceholders(player, CC.translate("&6点击更改设置！")));
        } else if (Objects.equals(TimeCategory.valueOf(time), TimeCategory.MONTHLY)) {
            onClick(hologram, PlaceholderAPI.setPlaceholders(player, CC.translate("&7" + MonthlyResetDayBeforeNow + " 天后重置")));
            hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("")));
            onClick(hologram, PlaceholderAPI.setPlaceholders(player, CC.translate("&6点击更改设置！")));
        } else if (Objects.equals(TimeCategory.valueOf(time), TimeCategory.WEEKLY)) {
            onClick(hologram, PlaceholderAPI.setPlaceholders(player, CC.translate("&7" + WeeklyResetDayBeforeNow + " 天后重置")));
            hologram.appendTextLine(PlaceholderAPI.setPlaceholders(player, CC.translate("")));
            onClick(hologram, PlaceholderAPI.setPlaceholders(player, CC.translate("&6点击更改设置！")));
        }
    }

    private TextLine onClick(Hologram hologram, String text) {
        TextLine textLine = hologram.appendTextLine(text);
        textLine.setTouchHandler(new TouchHandler() {
            public void onTouch(Player player) {
                new Menu().openMenu(player);
            }
        });
        return textLine;
    }

    public static String padStringToLength(String inputString) {
        int currentLength = calculateLength(inputString);
        int targetLength = LeaderBoard.getInstance().getConfig().getInt("Holograms.targetLength");
        int intervalCount = targetLength - currentLength;
        if (intervalCount <= 0) {
            return inputString;
        } else {
            String padding = " ".repeat(intervalCount);
            String outputString = inputString.replace("%interval%", padding);
            return outputString;
        }
    }

    public static int calculateLength(String inputString) {
        boolean skipNextChar = false;
        int length = 0;
        for (int i = 0; i < inputString.length(); i++) {
            char c = inputString.charAt(i);
            if (skipNextChar) {
                skipNextChar = false;
            } else if (c == '§') {
                skipNextChar = true;
            } else {
                length++;
            }
        }
        return length;
    }

}
