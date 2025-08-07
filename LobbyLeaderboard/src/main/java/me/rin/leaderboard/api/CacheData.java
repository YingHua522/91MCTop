package me.rin.leaderboard.api;

import java.util.HashMap;

import me.rin.leaderboard.api.category.TimeCategory;
import org.bukkit.entity.Player;

public class CacheData {
  public static HashMap<Player, String> MODE = new HashMap<>();
  public static HashMap<Player, TimeCategory> TIME = new HashMap<>();
  public static HashMap<Player, ViewCategory> VIEW = new HashMap<>();
  public static HashMap<Player, AlignmentCategory> ALIGNMENT = new HashMap<>();
  public static HashMap<Player, Boolean> ISDISCARD = new HashMap<>();
}
