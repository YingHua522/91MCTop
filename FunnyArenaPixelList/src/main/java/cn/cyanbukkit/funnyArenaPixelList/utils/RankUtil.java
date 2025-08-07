package cn.cyanbukkit.funnyArenaPixelList.utils;

import lombok.NonNull;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.cacheddata.CachedDataManager;
import net.luckperms.api.model.user.User;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.Objects;
import java.util.UUID;

public class RankUtil {

  @NonNull
  public static CachedDataManager getCd(@NonNull User u) {
    return u.getCachedData();
  }

  public static String getPlayerRank(@NonNull String name) {
    Player player = Bukkit.getPlayer(name);
    if (player == null) return "";
    User user = LuckPermsProvider.get().getUserManager().getUser(player.getUniqueId());
    return user != null ? Objects.requireNonNullElse(getCd(user).getMetaData().getPrefix(), "") : "";
  }
  
  public static String getPlayerRank(@NonNull UUID uuid) {
    User user = LuckPermsProvider.get().getUserManager().getUser(uuid);
    return user != null ? Objects.requireNonNullElse(getCd(user).getMetaData().getPrefix(), "") : "";
  }
  
  public static String getPlayerSuffix(@NonNull String name) {
    Player player = Bukkit.getPlayer(name);
    if (player == null) return "";
    User user = LuckPermsProvider.get().getUserManager().getUser(player.getUniqueId());
    return user != null ? Objects.requireNonNullElse(getCd(user).getMetaData().getSuffix(), "") : "";
  }
  
  public static String getPlayerSuffix(@NonNull UUID uuid) {
    User user = LuckPermsProvider.get().getUserManager().getUser(uuid);
    return user != null ? Objects.requireNonNullElse(getCd(user).getMetaData().getSuffix(), "") : "";
  }
  
  public static String getPlayerRankColor(@NonNull String name) {
    Player player = Bukkit.getPlayer(name);
    if (player == null) return "§7";
    User user = LuckPermsProvider.get().getUserManager().getUser(player.getUniqueId());
    String prefix = user != null ? getCd(user).getMetaData().getPrefix() : null;
    return prefix != null && prefix.length() >= 2 ? prefix.substring(0, 2) : "§7";
  }
  
  public static String getPlayerRankColor(@NonNull UUID uuid) {
    User user = LuckPermsProvider.get().getUserManager().getUser(uuid);
    String prefix = user != null ? getCd(user).getMetaData().getPrefix() : null;
    return prefix != null && prefix.length() >= 2 ? prefix.substring(0, 2) : "§7";
  }
  
  public static String getPlayerName(@NonNull String name) {
    return name;
  }
  
  public static String getPlayerColoredName(@NonNull String name) {
    Player player = Bukkit.getPlayer(name);
    if (player == null) return "§7" + name;
    User user = LuckPermsProvider.get().getUserManager().getUser(player.getUniqueId());
    String prefix = user != null ? getCd(user).getMetaData().getPrefix() : "§7";
    prefix = Objects.requireNonNullElse(prefix, "§7");
    return "§7".equalsIgnoreCase(prefix) ? prefix + name : prefix + " " + name;
  }
  
  public static String getPlayerColoredName(@NonNull UUID uuid) {
    User user = LuckPermsProvider.get().getUserManager().getUser(uuid);
    String prefix = user != null ? getCd(user).getMetaData().getPrefix() : "§7";
    prefix = Objects.requireNonNullElse(prefix, "§7");
    return "§7".equalsIgnoreCase(prefix) ? prefix + uuid : prefix + " " + uuid;
  }
  
  public static String getPlayerRealColoredName(@NonNull String name) {
    Player player = Bukkit.getPlayer(name);
    if (player == null) return "§7 §7";
    User user = LuckPermsProvider.get().getUserManager().getUser(player.getUniqueId());
    String prefix = user != null ? getCd(user).getMetaData().getPrefix() : "§7";
    prefix = Objects.requireNonNullElse(prefix, "§7");
    return prefix + " " + prefix;
  }
  
  public static String getPlayerRealColoredName(@NonNull UUID uuid) {
    User user = LuckPermsProvider.get().getUserManager().getUser(uuid);
    String prefix = user != null ? getCd(user).getMetaData().getPrefix() : "§7";
    prefix = Objects.requireNonNullElse(prefix, "§7");
    return prefix + " " + prefix;
  }
  
  public static boolean isPlayerNicked(@NonNull UUID uuid) {
    return getPlayerRealColoredName(uuid).equalsIgnoreCase(getPlayerColoredName(uuid));
  }
  
  public static boolean isPlayerNicked(@NonNull String name) {
    return getPlayerRealColoredName(name).equalsIgnoreCase(getPlayerColoredName(name));
  }
  
  public static boolean isPlayerNicked(@NonNull Player player) {
    return isPlayerNicked(player.getUniqueId());
  }
}
