package cn.cyanbukkit.funnyArenaPixelList.utils.database;

import cn.cyanbukkit.funnyArenaPixelList.FunnyArenaPixelList;
import java.util.UUID;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class Events implements Listener {
  @EventHandler
  public void onPlayerJoin(PlayerJoinEvent event) {
    Player player = event.getPlayer();
    UUID uuid = player.getUniqueId();
    FunnyArenaPixelList.instance.getData().savePlayerData(uuid, player.getName(),
                                                          "ALL", "LLTIME",
                                                          "TOP", "ALL",
                                                          "CENTER");
    FunnyArenaPixelList.instance.getHologramsManager().createHolograms(player);
  }
  
  @EventHandler
  public void onPlayerQuit(PlayerQuitEvent event) {
    Player player = event.getPlayer();
    FunnyArenaPixelList.instance.getHologramsManager().removeHolograms(player);
  }
}
