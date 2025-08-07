package me.rin.leaderboard.manager.type;

import me.clip.placeholderapi.PlaceholderAPI;
import me.rin.leaderboard.api.category.mode.BedWarsCategory;
import me.rin.leaderboard.api.category.TimeCategory;
import me.rin.leaderboard.database.SQLTool;
import me.rin.leaderboard.utils.StringUtil;
import me.rin.leaderboard.utils.chat.CC;
import me.rin.leaderboard.utils.rank.RankUtil;
import org.bukkit.entity.Player;

import java.util.*;

public class BedWarsLines {

    public static List<String> getSelectorLines(Player player) {
        List<String> list = new ArrayList<>();
        UUID uuid = player.getUniqueId();

        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&b&l&n排行榜设置")));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7模式: &a" + BedWarsCategory.valueOf(SQLTool.get(uuid, "mode")).getDisplayName())));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7时间: &a" + TimeCategory.valueOf(SQLTool.get(uuid, "time")).getDisplayName())));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7视图: &a" + ViewCategory.valueOf(SQLTool.get(uuid, "view")).getDisplayName())));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7玩家: &a全部")));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&6点击更改设置！")));

        return list;
    }

    public static List<String> getFirstLines(Player player) {
        List<String> list = new ArrayList<>();
        UUID uuid = player.getUniqueId();

        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&b&l&n起床战争等级")));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7所有模式")));

        if (AlignmentCategory.valueOf(SQLTool.get(uuid, "alignment")) == AlignmentCategory.CENTER) {
            if (ViewCategory.valueOf(SQLTool.get(uuid, "view")) == ViewCategory.TOP) {
                for (int i = 1; i <= 10; i++) {
                    list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_bw1058_player_level_raw_" + i + "_alltime_color%%ajlb_lb_bw1058_player_level_raw_" + i + "_alltime_name% &8- &e%ajlb_lb_bw1058_player_level_raw_" + i + "_alltime_value%")));
                }
                list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&e%ajlb_position_bw1058_player_level_raw_alltime%. " + RankUtil.getPlayerRankColor(uuid) + "&n%player_name%&f &8- &e%ajlb_value_bw1058_player_level_raw_alltime%")));
            } else {
                list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&c此类别暂未推出")));
            }
        } else {
            if (ViewCategory.valueOf(SQLTool.get(uuid, "view")) == ViewCategory.TOP) {
                for (int i = 1; i <= 10; i++) {
                    list.add(StringUtil.padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_bw1058_player_level_raw_" + i + "_alltime_color%%ajlb_lb_bw1058_player_level_raw_" + i + "_alltime_name% %interval% &7'\" &e%ajlb_lb_bw1058_player_level_raw_" + i + "_alltime_value%"))));
                }
                list.add(StringUtil.padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e%ajlb_position_bw1058_player_level_raw_alltime%. " + RankUtil.getPlayerRankColor(uuid) + "&n%player_name%&f %interval% &7'\" &e%ajlb_value_bw1058_player_level_raw_alltime%"))));
            } else {
                list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&c此类别暂未推出")));
            }
        }

        List<String> time = getTimeLines(player, TimeCategory.LIFETIME);
        list.addAll(time);

        return list;
    }

    public static List<String> getSecondLines(Player player) {
        List<String> list = new ArrayList<>();
        UUID uuid = player.getUniqueId();
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&b&l&n排行榜设置")));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7模式: &a" + BedWarsCategory.valueOf(SQLTool.get(uuid, "mode")).getDisplayName())));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7时间: &a" + TimeCategory.valueOf(SQLTool.get(uuid, "time")).getDisplayName())));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7视图: &a" + ViewCategory.valueOf(SQLTool.get(uuid, "view")).getDisplayName())));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7玩家: &a全部")));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&6点击更改设置！")));
        return list;
    }

    public static List<String> getThirdLines(Player player) {
        List<String> list = new ArrayList<>();
        UUID uuid = player.getUniqueId();
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&b&l&n排行榜设置")));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7模式: &a" + BedWarsCategory.valueOf(SQLTool.get(uuid, "mode")).getDisplayName())));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7时间: &a" + TimeCategory.valueOf(SQLTool.get(uuid, "time")).getDisplayName())));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7视图: &a" + ViewCategory.valueOf(SQLTool.get(uuid, "view")).getDisplayName())));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7玩家: &a全部")));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&6点击更改设置！")));
        return list;
    }

    public static List<String> getFourthLines(Player player) {
        List<String> list = new ArrayList<>();
        UUID uuid = player.getUniqueId();
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&c此类别不存在第四排行,如果你看见了此排行榜,请联系管理员！")));
        return list;
    }

    public static List<String> getTimeLines(Player player, TimeCategory category) {
        List<String> list = new ArrayList<>();
        UUID uuid = player.getUniqueId();

        Calendar calendar = Calendar.getInstance();
        int currentDayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
        int currentDayOfMonth = calendar.get(Calendar.DATE);
        int maximumDayOfWeek = calendar.getActualMaximum(Calendar.DAY_OF_WEEK);
        int maximumDayOfMonth = calendar.getActualMaximum(Calendar.DATE);
        int WeeklyResetDayBeforeNow = maximumDayOfWeek - currentDayOfWeek;
        int MonthlyResetDayBeforeNow = maximumDayOfMonth - currentDayOfMonth;
        int hours = calendar.get(Calendar.HOUR);
        int minutes = calendar.get(Calendar.MINUTE);

        if (category.equals(TimeCategory.LIFETIME)) {
            list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7永不重置")));
            list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&6点击更改设置！")));
        } else if (category.equals(TimeCategory.MONTHLY)) {
            list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7" + MonthlyResetDayBeforeNow + " 天后重置")));
            list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&6点击更改设置！")));
        } else if (category.equals(TimeCategory.WEEKLY)) {
            list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7" + WeeklyResetDayBeforeNow + " 天后重置")));
            list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&6点击更改设置！")));
        }

        return list;
    }
}
