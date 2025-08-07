package me.rin.leaderboard.listeners;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.ListeningWhitelist;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.injector.GamePhase;
import me.rin.leaderboard.LeaderBoard;
import me.rin.leaderboard.api.PlayerData;
import me.rin.leaderboard.utils.holographic.HolographicLine;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import javax.annotation.Nonnull;

public class PacketListener extends PacketAdapter {

    public PacketListener(@Nonnull JavaPlugin plugin) {
        super(PacketAdapter.params().listenerPriority(ListenerPriority.NORMAL).serverSide()
                .clientSide().optionAsync().gamePhase(GamePhase.PLAYING)
                .types(PacketType.Play.Client.USE_ENTITY)
                .plugin(plugin));
    }

    @Override
    public void onPacketReceiving(PacketEvent event) {
        Integer entityId = event.getPacket().getIntegers().readSafely(0);
        Player player = event.getPlayer();
        PlayerData pd = LeaderBoard.getPlayerManager().get(player);
        pd.getHolograms().onClick(entityId);
    }
}
