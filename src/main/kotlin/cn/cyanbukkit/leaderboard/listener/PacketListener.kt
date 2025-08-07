package cn.cyanbukkit.leaderboard.listener

import cn.cyanbukkit.leaderboard.cyanlib.launcher.CyanPluginLauncher.cyanPlugin
import com.comphenix.protocol.PacketType
import com.comphenix.protocol.events.ListenerPriority
import com.comphenix.protocol.events.PacketAdapter
import com.comphenix.protocol.events.PacketEvent
import com.comphenix.protocol.injector.GamePhase

object PacketListener : PacketAdapter(
    params().listenerPriority(ListenerPriority.NORMAL).serverSide()
        .clientSide().optionAsync().gamePhase(GamePhase.PLAYING)
        .types(PacketType.Play.Client.USE_ENTITY)
        .plugin(cyanPlugin)
) {


    override fun onPacketReceiving(event: PacketEvent) {
        val entityId = event.packet.integers.readSafely(0)
        val player = event.player
        // TODO: 点击打开GUI

//        pd.getHolograms().onClick(entityId)
    }

}