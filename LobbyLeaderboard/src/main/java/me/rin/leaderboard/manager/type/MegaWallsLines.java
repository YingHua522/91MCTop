package me.rin.leaderboard.manager.type;

import me.clip.placeholderapi.PlaceholderAPI;
import me.rin.leaderboard.api.category.TimeCategory;
import me.rin.leaderboard.api.category.mode.MegaWallsCategory;
import me.rin.leaderboard.database.SQLTool;
import me.rin.leaderboard.utils.StringUtil;
import me.rin.leaderboard.utils.chat.CC;
import me.rin.leaderboard.utils.rank.RankUtil;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.UUID;

public class MegaWallsLines {

    public static List<String> getSelectorLines(Player player) {
        List<String> list = new ArrayList<>();
        UUID uuid = player.getUniqueId();

        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&b&l&n排行榜设置")));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7视图: &a" + ViewCategory.valueOf(SQLTool.get(uuid, "view")).getDisplayName())));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7玩家: &a全部")));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7时间: &a" + TimeCategory.valueOf(SQLTool.get(uuid, "time")).getDisplayName())));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7职业: &a" + MegaWallsCategory.valueOf(SQLTool.get(uuid, "mode")).getDisplayName())));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&6点击更改设置！")));

        return list;
    }

    public static List<String> getThirdLines(Player player) {
        List<String> list = new ArrayList<>();
        UUID uuid = player.getUniqueId();

        String time = SQLTool.get(uuid, "time");
        String mode = SQLTool.get(uuid, "mode");

        String ModePlaceHolder = MegaWallsCategory.valueOf(mode).getPlaceHolderMasterPoints();
        String TimePlaceHolder = TimeCategory.valueOf(time).getPlaceHolder();

        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&b&l&n" + TimeCategory.valueOf(time).getDisplayName() + " 职业积分")));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7" + MegaWallsCategory.valueOf(mode).getDisplayName())));


        if (AlignmentCategory.valueOf(SQLTool.get(uuid, "alignment")) == AlignmentCategory.CENTER) {
            if (ViewCategory.valueOf(SQLTool.get(uuid, "view")) == ViewCategory.TOP) {
                for (int i = 1; i <= 10; i++) {
                    list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% &8- &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%")));
                }

                String a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                if (a.equalsIgnoreCase("-1")) {
                    list.add(CC.translate("&7你还没有任何数据。"));
                } else {
                    list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&e%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%. " + RankUtil.getPlayerRankColor(uuid) + "&n%player_name% &8- &e%ajlb_value_" + ModePlaceHolder + "_" + TimePlaceHolder + "%")));
                }
            } else {
                String a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                player.sendMessage(a);

                if (a.equalsIgnoreCase("..")) {
                    a = "0";
                }
                int b = Integer.parseInt(a);
                player.sendMessage(String.valueOf(b));
                if (b <= 5) {
                    a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                    for (int i = 1; i <= 11; i++) {
                        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% &8- &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%")));
                    }
                } else {
                    a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                    for (int i = b - 5; i < b; i++) {
                        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% &8- &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%")));
                    }
                    list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&e%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%. " + RankUtil.getPlayerRankColor(uuid) + "&n%player_name% &8- &e%ajlb_value_" + ModePlaceHolder + "_" + TimePlaceHolder + "%")));
                    for (int i = b + 1; i < b + 6; i++) {
                        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% &8- &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%")));
                    }
                }
            }
        } else {
            if (ViewCategory.valueOf(SQLTool.get(uuid, "view")) == ViewCategory.TOP) {
                for (int i = 1; i <= 10; i++) {
                    list.add(StringUtil.padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% %interval% &7'\" &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%"))));
                }
                String a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                if (a.equalsIgnoreCase("-1")) {
                    list.add(CC.translate("&7你还没有任何数据。"));
                } else {
                    list.add(StringUtil.padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%. " + RankUtil.getPlayerRankColor(uuid) + "&n%player_name%&f %interval% &7'\" &e%ajlb_value_" + ModePlaceHolder + "_" + TimePlaceHolder + "%"))));
                }
            } else {
                String a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                player.sendMessage(a);

                if (a.equalsIgnoreCase("..")) {
                    a = "0";
                }
                int b = Integer.parseInt(a);
                player.sendMessage(String.valueOf(b));
                if (b <= 5) {
                    a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                    for (int i = 1; i <= 11; i++) {
                        list.add(StringUtil.padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% %interval% &7'\" &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%"))));
                    }
                } else {
                    a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                    for (int i = b - 5; i < b; i++) {
                        list.add(StringUtil.padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% %interval% &7'\" &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%"))));
                    }
                    list.add(StringUtil.padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%. " + RankUtil.getPlayerRankColor(uuid) + "&n%player_name%&f %interval% &7'\" &e%ajlb_value_" + ModePlaceHolder + "_" + TimePlaceHolder + "%"))));
                    for (int i = b + 1; i < b + 6; i++) {
                        list.add(StringUtil.padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% %interval% &7'\" &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%"))));
                    }
                }
            }
        }

        list.addAll(getTimeLines(player, TimeCategory.valueOf(time)));

        return CC.translate(list);
    }

    public static List<String> getFirstLines(Player player) {
        List<String> list = new ArrayList<>();
        UUID uuid = player.getUniqueId();

        String time = SQLTool.get(uuid, "time");
        String mode = SQLTool.get(uuid, "mode");

        String ModePlaceHolder = MegaWallsCategory.valueOf(mode).getPlaceHolderWin();
        String TimePlaceHolder = TimeCategory.valueOf(time).getPlaceHolder();

        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&b&l&n" + TimeCategory.valueOf(time).getDisplayName() + " 最终击杀")));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7" + MegaWallsCategory.valueOf(mode).getDisplayName())));

        if (AlignmentCategory.valueOf(SQLTool.get(uuid, "alignment")) == AlignmentCategory.CENTER) {
            if (ViewCategory.valueOf(SQLTool.get(uuid, "view")) == ViewCategory.TOP) {
                for (int i = 1; i <= 10; i++) {
                    list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% &8- &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%")));
                }

                String a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                if (a.equalsIgnoreCase("-1")) {
                    list.add(CC.translate("&7你还没有任何数据。"));
                } else {
                    list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&e%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%. " + RankUtil.getPlayerRankColor(uuid) + "&n%player_name% &8- &e%ajlb_value_" + ModePlaceHolder + "_" + TimePlaceHolder + "%")));
                }
            } else {
                String a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                player.sendMessage(a);

                if (a.equalsIgnoreCase("..")) {
                    a = "0";
                }
                int b = Integer.parseInt(a);
                player.sendMessage(String.valueOf(b));
                if (b <= 5) {
                    a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                    for (int i = 1; i <= 11; i++) {
                        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% &8- &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%")));
                    }
                } else {
                    a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                    for (int i = b - 5; i < b; i++) {
                        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% &8- &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%")));
                    }
                    list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&e%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%. " + RankUtil.getPlayerRankColor(uuid) + "&n%player_name% &8- &e%ajlb_value_" + ModePlaceHolder + "_" + TimePlaceHolder + "%")));
                    for (int i = b + 1; i < b + 6; i++) {
                        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% &8- &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%")));
                    }
                }
            }
        } else {
            if (ViewCategory.valueOf(SQLTool.get(uuid, "view")) == ViewCategory.TOP) {
                for (int i = 1; i <= 10; i++) {
                    list.add(StringUtil.padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% %interval% &7'\" &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%"))));
                }
                String a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                if (a.equalsIgnoreCase("-1")) {
                    list.add(CC.translate("&7你还没有任何数据。"));
                } else {
                    list.add(StringUtil.padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%. " + RankUtil.getPlayerRankColor(uuid) + "&n%player_name%&f %interval% &7'\" &e%ajlb_value_" + ModePlaceHolder + "_" + TimePlaceHolder + "%"))));
                }
            } else {
                String a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                player.sendMessage(a);

                if (a.equalsIgnoreCase("..")) {
                    a = "0";
                }
                int b = Integer.parseInt(a);
                player.sendMessage(String.valueOf(b));
                if (b <= 5) {
                    a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                    for (int i = 1; i <= 11; i++) {
                        list.add(StringUtil.padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% %interval% &7'\" &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%"))));
                    }
                } else {
                    a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                    for (int i = b - 5; i < b; i++) {
                        list.add(StringUtil.padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% %interval% &7'\" &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%"))));
                    }
                    list.add(StringUtil.padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%. " + RankUtil.getPlayerRankColor(uuid) + "&n%player_name%&f %interval% &7'\" &e%ajlb_value_" + ModePlaceHolder + "_" + TimePlaceHolder + "%"))));
                    for (int i = b + 1; i < b + 6; i++) {
                        list.add(StringUtil.padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% %interval% &7'\" &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%"))));
                    }
                }
            }
        }

        list.addAll(getTimeLines(player, TimeCategory.valueOf(time)));

        return CC.translate(list);
    }

    public static List<String> getSecondLines(Player player) {
        List<String> list = new ArrayList<>();
        UUID uuid = player.getUniqueId();

        String time = SQLTool.get(uuid, "time");
        String mode = SQLTool.get(uuid, "mode");

        String ModePlaceHolder = MegaWallsCategory.valueOf(mode).getPlaceHolderWin();
        String TimePlaceHolder = TimeCategory.valueOf(time).getPlaceHolder();

        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&b&l&n" + TimeCategory.valueOf(time).getDisplayName() + " 胜场")));
        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&7" + MegaWallsCategory.valueOf(mode).getDisplayName())));


        if (AlignmentCategory.valueOf(SQLTool.get(uuid, "alignment")) == AlignmentCategory.CENTER) {
            if (ViewCategory.valueOf(SQLTool.get(uuid, "view")) == ViewCategory.TOP) {
                for (int i = 1; i <= 10; i++) {
                    list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% &8- &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%")));
                }

                String a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                if (a.equalsIgnoreCase("-1")) {
                    list.add(CC.translate("&7你还没有任何数据。"));
                } else {
                    list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&e%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%. " + RankUtil.getPlayerRankColor(uuid) + "&n%player_name% &8- &e%ajlb_value_" + ModePlaceHolder + "_" + TimePlaceHolder + "%")));
                }
            } else {
                String a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                player.sendMessage(a);

                if (a.equalsIgnoreCase("..")) {
                    a = "0";
                }
                int b = Integer.parseInt(a);
                player.sendMessage(String.valueOf(b));
                if (b <= 5) {
                    a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                    for (int i = 1; i <= 11; i++) {
                        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% &8- &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%")));
                    }
                } else {
                    a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                    for (int i = b - 5; i < b; i++) {
                        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% &8- &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%")));
                    }
                    list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&e%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%. " + RankUtil.getPlayerRankColor(uuid) + "&n%player_name% &8- &e%ajlb_value_" + ModePlaceHolder + "_" + TimePlaceHolder + "%")));
                    for (int i = b + 1; i < b + 6; i++) {
                        list.add(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% &8- &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%")));
                    }
                }
            }
        } else {
            if (ViewCategory.valueOf(SQLTool.get(uuid, "view")) == ViewCategory.TOP) {
                for (int i = 1; i <= 10; i++) {
                    list.add(StringUtil.padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% %interval% &7'\" &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%"))));
                }
                String a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                if (a.equalsIgnoreCase("-1")) {
                    list.add(CC.translate("&7你还没有任何数据。"));
                } else {
                    list.add(StringUtil.padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%. " + RankUtil.getPlayerRankColor(uuid) + "&n%player_name%&f %interval% &7'\" &e%ajlb_value_" + ModePlaceHolder + "_" + TimePlaceHolder + "%"))));
                }
            } else {
                String a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                player.sendMessage(a);

                if (a.equalsIgnoreCase("..")) {
                    a = "0";
                }
                int b = Integer.parseInt(a);
                player.sendMessage(String.valueOf(b));
                if (b <= 5) {
                    a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                    for (int i = 1; i <= 11; i++) {
                        list.add(StringUtil.padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% %interval% &7'\" &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%"))));
                    }
                } else {
                    a = PlaceholderAPI.setPlaceholders(player, "%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%");
                    for (int i = b - 5; i < b; i++) {
                        list.add(StringUtil.padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% %interval% &7'\" &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%"))));
                    }
                    list.add(StringUtil.padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e%ajlb_position_" + ModePlaceHolder + "_" + TimePlaceHolder + "%. " + RankUtil.getPlayerRankColor(uuid) + "&n%player_name%&f %interval% &7'\" &e%ajlb_value_" + ModePlaceHolder + "_" + TimePlaceHolder + "%"))));
                    for (int i = b + 1; i < b + 6; i++) {
                        list.add(StringUtil.padStringToLength(PlaceholderAPI.setPlaceholders(player, CC.translate("&e" + i + ". §7%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_color%%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_name% %interval% &7'\" &e%ajlb_lb_" + ModePlaceHolder + "_" + i + "_" + TimePlaceHolder + "_value%"))));
                    }
                }
            }
        }

        list.addAll(getTimeLines(player, TimeCategory.valueOf(time)));

        return CC.translate(list);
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
