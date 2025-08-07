package cn.cyanbukkit.leaderboard.ui

import cn.cyanbukkit.leaderboard.cyanlib.ItemBuilder
import cn.cyanbukkit.leaderboard.cyanlib.inventory.ClickableItem
import cn.cyanbukkit.leaderboard.cyanlib.inventory.content.InventoryContents
import cn.cyanbukkit.leaderboard.cyanlib.inventory.content.InventoryProvider
import cn.cyanbukkit.leaderboard.cyanlib.launcher.CyanPluginLauncher.cyanPlugin
import cn.cyanbukkit.leaderboard.type.data.hologramData
import jdk.nashorn.internal.objects.NativeArray.forEach
import org.bukkit.Material
import org.bukkit.entity.Player

class LeaderHeadMenu(
    val hologramType : String
) : InventoryProvider {


    val NO_SELECT  =   "   &7"
    val SELECTED   = "&a➠ &7"

    /**
     * 方便快速找到 因为点击
     */
    val group = hologramData[hologramType]!!.group

    override fun init(
        player: Player,
        contents: InventoryContents
    ) {
        contents.set(1,2, ClickableItem.of(mode.apply {
            val lore = mutableListOf<String>()
            lore.addAll(getCate())
            lore.add("§6")
            lore.addAll(UITextContent.line)
            lore(lore)
        }.build()) {

        })
        contents.set(1,3, ClickableItem.of(time.apply {
            val lore = mutableListOf<String>()
            lore.addAll(getCate())
            lore.add("§6")
            lore.addAll(UITextContent.line)
            lore(lore)
        }.build()) {

        })
        contents.set(1,3, ClickableItem.of(view.apply {
            val lore = mutableListOf<String>()
            lore.addAll(getCate())
            lore.add("§6")
            lore.addAll(UITextContent.line)
            lore(lore)
        }.build()) {

        })
        contents.set(1,4, ClickableItem.of(playerItem.apply {
            val lore = mutableListOf<String>()
            lore.addAll(getCate())
            lore.add("§6")
            lore.addAll(UITextContent.line)
            lore(lore)
        }.build()) {

        })
        contents.set(1,5, ClickableItem.of(textArgs.apply {
            val lore = mutableListOf<String>()
            lore.addAll(getCate())
            lore.add("§6")
            lore.addAll(UITextContent.line)
            lore(lore)
        }.build()) {

        })
        contents.set(3,3, ClickableItem.of(cancel.apply {
            val lore = mutableListOf<String>()
            lore.addAll(getCate())
            lore.add("§6")
            lore.addAll(UITextContent.line)
        }.build()) {

        })
        contents.set(3,5, ClickableItem.of(confirm.apply {
            val lore = mutableListOf<String>()
            lore.addAll(getCate())
            lore.add("§6")
            lore.addAll(UITextContent.line)
        }.build()) {

        })
    }

    val mode = ItemBuilder(Material.getMaterial(cyanPlugin.config.getString("Metrial"))).apply {

    }
    val time = ItemBuilder(Material.WATCH).apply {

    }
    val view = ItemBuilder(Material.LADDER).apply {

    }
    val playerItem = ItemBuilder(Material.SKULL_ITEM).apply {

    }
    val textArgs = ItemBuilder(Material.ITEM_FRAME).apply {

    }
    val confirm = ItemBuilder(Material.STAINED_CLAY).apply {
        durability(13)
        name("§a应用更改")
        lore("§e点击应用更改")
    }
    val cancel = ItemBuilder(Material.STAINED_CLAY).apply {
        durability(14)
        name("§c放弃更改")
        lore("§e关闭菜单并放弃更改")
    }

    fun getCate() : List<String> {
        group.forEach {
            it.
        }
    }


}