package me.rin.leaderboard.api;

import lombok.Data;
import me.rin.leaderboard.manager.Holograms;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.UUID;

@Data
public class PlayerData {

    UUID uuid;
    Holograms holograms;

    public PlayerData(UUID uuid){
        this.uuid = uuid;
        holograms = new Holograms(getPlayer());
        holograms.init();
    }

    public Player getPlayer(){
        return Bukkit.getPlayer(uuid);
    }
}
