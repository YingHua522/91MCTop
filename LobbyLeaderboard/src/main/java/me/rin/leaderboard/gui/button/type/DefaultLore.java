package me.rin.leaderboard.gui.button.type;

import me.rin.leaderboard.api.CacheData;
import me.rin.leaderboard.api.category.TimeCategory;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class DefaultLore {

    static String notSelected = "   &7";
    static String Selected = "&a➠ &7";

    public static List<String> Time(Player player) {
        List<String> lores = new ArrayList<>();
        lores.add(" ");
        TimeCategory category = CacheData.TIME.get(player);
        for (int i = TimeCategory.getMinId(); i <= TimeCategory.getMaxId(); i++) {
            lores.add((category == TimeCategory.getById(i)) ? (Selected + TimeCategory.getById(i).getDisplayName()) : (notSelected + TimeCategory.getById(i).getDisplayName()));
        }
        lores.add(" ");
        lores.add("&8此设置在所有大厅间同步 ");
        lores.add(" ");
        lores.add("&8排行榜的数据存在缓存 ");
        lores.add("&8因此不会实时更新 ");
        lores.add(" ");
        lores.add("&e左键/右键点击更改！");
        return lores;
    }

    public static List<String> View(Player player) {
        List<String> lores = new ArrayList<>();
        lores.add(" ");
        ViewCategory category = CacheData.VIEW.get(player);
        for (int i = ViewCategory.getMinId(); i <= ViewCategory.getMaxId(); i++) {
            lores.add((category == ViewCategory.getById(i)) ? (Selected + ViewCategory.getById(i).getDisplayName()) : (notSelected + ViewCategory.getById(i).getDisplayName()));
        }
        lores.add(" ");
        lores.add("&8此设置在所有大厅间同步 ");
        lores.add(" ");
        lores.add("&8排行榜的数据存在缓存 ");
        lores.add("&8因此不会实时更新 ");
        lores.add(" ");
        lores.add("&e左键/右键点击更改！");
        return lores;
    }

    public static List<String> PlayerType(Player player) {
        List<String> lores = new ArrayList<>();
        lores.add(" ");
        lores.add(Selected + "&7全部");
        lores.add(" ");
        lores.add("&8此设置在所有大厅间同步 ");
        lores.add(" ");
        lores.add("&8排行榜的数据存在缓存 ");
        lores.add("&8因此不会实时更新 ");
        lores.add(" ");
        lores.add("&e左键/右键点击更改！");
        return lores;
    }

    public static List<String> Alignment(Player player) {
        List<String> lores = new ArrayList<>();
        lores.add(" ");
        AlignmentCategory category = CacheData.ALIGNMENT.get(player);
        for (int i = AlignmentCategory.getMinId(); i <= AlignmentCategory.getMaxId(); i++) {
            lores.add((category == AlignmentCategory.getById(i)) ? (Selected + AlignmentCategory.getById(i).getDisplayName()) : (notSelected + AlignmentCategory.getById(i).getDisplayName()));
        }
        lores.add(" ");
        lores.add("&c侧边对齐方式在使用 ");
        lores.add("&c原版字体时显示效果最佳 ");
        lores.add(" ");
        lores.add("&8此设置在所有大厅间同步 ");
        lores.add(" ");
        lores.add("&8排行榜的数据存在缓存 ");
        lores.add("&8因此不会实时更新 ");
        lores.add(" ");
        lores.add("&e左键/右键点击更改！");
        return lores;
    }

}
