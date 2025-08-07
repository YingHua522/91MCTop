package me.rin.leaderboard.gui.button.type;

import me.rin.leaderboard.api.CacheData;
import me.rin.leaderboard.api.category.mode.MegaWallsCategory;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class MegaWallsLores {

  static String notSelected = "   &7";
  static String Selected = "&a➠ &7";

  public static List<String> Mode(Player player) {
    List<String> lores = new ArrayList<>();
    lores.add(" ");

    MegaWallsCategory selected = MegaWallsCategory.valueOf(CacheData.MODE.get(player));
    List<MegaWallsCategory> allModes = new ArrayList<>();

    // 收集所有模式
    for (int i = MegaWallsCategory.getMinId(); i <= MegaWallsCategory.getMaxId(); i++) {
      allModes.add(MegaWallsCategory.getById(i));
    }

    int total = allModes.size();
    int selectedIndex = allModes.indexOf(selected);
    int baseWindowSize = 10; // 基础窗口大小
    int dynamicWindowSize = baseWindowSize; // 实际窗口大小（可能动态调整）
    int centerPosition = 5; // 选中项在基础窗口中的中心位置（第6位）

    if (total <= baseWindowSize) {
      //直接显示所有模式
      for (MegaWallsCategory mode : allModes) {
        lores.add((mode == selected) ? Selected + mode.getDisplayName() : notSelected + mode.getDisplayName());
      }
    } else {
      //初始窗口计算
      int start = selectedIndex - centerPosition;
      int end = start + baseWindowSize;

      //头部越界修正
      if (start < 0) {
        end += Math.abs(start);
        start = 0;
      }
      //尾部越界修正
      if (end > total) {
        start -= (end - total);
        end = total;
      }

      //确定省略号状态
      boolean hasHead = start > 0;
      boolean hasTail = end < total;

      //动态调整窗口大小（如果有双省略号则减少窗口）
      if (hasHead && hasTail) {
        dynamicWindowSize = baseWindowSize - 1; // 显示9个条目
        //重新计算窗口使选中项居中
        start = selectedIndex - (dynamicWindowSize / 2);
        end = start + dynamicWindowSize;
        //二次越界修正
        if (start < 0) {
          end += Math.abs(start);
          start = 0;
        }
        if (end > total) {
          start -= (end - total);
          end = total;
        }
        //更新省略号状态（可能因二次修正改变）
        hasHead = start > 0;
        hasTail = end < total;
      }

      //添加头部省略号（不调整start）
      if (hasHead) {
        lores.add(notSelected + "...");
      }

      //添加实际条目
      for (int i = start; i < end; i++) {
        MegaWallsCategory mode = allModes.get(i);
        String line = (mode == selected) ?
                Selected + mode.getDisplayName() :
                notSelected + mode.getDisplayName();
        lores.add(line);
      }

      //添加尾部省略号
      if (hasTail) {
        lores.add(notSelected + "...");
      }
    }

    //固定底部说明文本
    lores.add(" ");
    lores.add("&8此设置在所有大厅间同步");
    lores.add(" ");
    lores.add("&8排行榜的数据存在缓存");
    lores.add("&8因此不会实时更新");
    lores.add(" ");
    lores.add("&e左键/右键点击更改！");

    return lores;
  }

}
