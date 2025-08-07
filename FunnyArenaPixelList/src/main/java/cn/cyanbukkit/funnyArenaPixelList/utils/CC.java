package cn.cyanbukkit.funnyArenaPixelList.utils;

import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.entity.Player;

import java.util.List;

public class CC {
  public static String tr(String s) {
    return s.replaceAll("&", "§");
  }

  public static String papiTr(String s, Player player) {
    return tr(PlaceholderAPI.setPlaceholders(player, s));
  }
  
  public static List<String> tr(List<String> lines) {
    lines.replaceAll(CC::tr);
    return lines;
  }
}
