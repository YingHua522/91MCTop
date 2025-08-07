package me.rin.leaderboard.utils.chat;

import java.util.List;
import org.bukkit.ChatColor;

public class CC {

  public static String translate(String s) {
    return ChatColor.translateAlternateColorCodes('&', s);
  }
  
  public static List<String> translate(List<String> lines) {
    lines.replaceAll(CC::translate);
    return lines;
  }

}
