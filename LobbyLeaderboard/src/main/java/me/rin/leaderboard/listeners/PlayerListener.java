package me.rin.leaderboard.listeners;

import me.rin.leaderboard.LeaderBoard;
import me.rin.leaderboard.api.CacheData;
import me.rin.leaderboard.database.SQLTool;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerListener implements Listener {
  @EventHandler
  public void onPlayerJoin(PlayerJoinEvent event) {
    Player player = event.getPlayer();
    SQLTool.initialization(player);
    //LeaderBoard.getHologramsManager().createHolograms(player);
    LeaderBoard.getPlayerManager().add(player);
    CacheData.ISDISCARD.put(player, Boolean.valueOf(true));
  }
  
  @EventHandler
  public void onPlayerQuit(PlayerQuitEvent event) {
    Player player = event.getPlayer();
    //LeaderBoard.getHologramsManager().removeHolgrams(player);
    LeaderBoard.getPlayerManager().remove(player);
    CacheData.ISDISCARD.remove(player);
  }

}
