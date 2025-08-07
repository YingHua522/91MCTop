package cn.cyanbukkit.funnyArenaPixelList.gui.button;


import java.util.ArrayList;
import java.util.List;

import cn.cyanbukkit.funnyArenaPixelList.category.*;
import cn.cyanbukkit.funnyArenaPixelList.database.CacheData;
import cn.cyanbukkit.funnyArenaPixelList.utils.ColorUtil;
import cn.cyanbukkit.funnyArenaPixelList.utils.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;


public class Buttons {
    private static final String    NOT_SELECTED = "   §7";
    private static final String    SELECTED = "§a➟ §7";
    private static final String    COMMON_LORE = "\n§8此设置在所有大厅间同步\n\n§8排行榜的数据存在缓存，因此不会实时更新\n\n§e左键/右键点击更改！";
    private              ItemStack item;
    private              ItemMeta  meta;

    private ItemStack createButton(Material material, String name, List<String> lores) {
        ItemStack item = new ItemBuilder(material)
                .name(ColorUtil.color("§a" + name))
                .lore(lores)
                .build();
        ItemMeta meta = item.getItemMeta();
        item.setItemMeta(meta);
        return item;
    }

    private void playClickSound(Player player) {
        player.playSound(player.getLocation(), Sound.CLICK, 1.0F, 1.0F);
    }
  
    public ItemStack Modes(Player player) {
        List<String> lores = new ArrayList<>();
        lores.add(" ");
        Mode currentMode = (Mode) CacheData.MODE.get(player);
        for (Mode mode : Mode.values()) {
            lores.add(mode.getId() == currentMode.getId() ? 
                     SELECTED + mode.getDisplayName() : 
                     NOT_SELECTED + mode.getDisplayName());
        }
        lores.add(" ");
        lores.add("§8此设置在所有大厅间同步");
        lores.add(" ");
        lores.add("§8排行榜的数据存在缓存，因此不会实时更新");
        lores.add(" ");
        lores.add("§e左键/右键点击更改！");
        this.item = new ItemBuilder(Material.BED).name(ColorUtil.color("§a模式")).lore(lores).build();
        this.meta = this.item.getItemMeta();
        this.item.setItemMeta(this.meta);
        playClickSound(player);
        return this.item;
    }
  
    public ItemStack Time(Player player) {
        List<String> lores = new ArrayList<>();
        lores.add(" ");
        if (CacheData.TIME.get(player) == TimeCategory.WEEKLY) {
            lores.add(SELECTED + "每周");
        } else {
            lores.add(NOT_SELECTED + "每周");
        }
        if (CacheData.TIME.get(player) == TimeCategory.MONTHLY) {
            lores.add(SELECTED + "每月");
        } else {
            lores.add(NOT_SELECTED + "每月");
        }
        if (CacheData.TIME.get(player) == TimeCategory.LIFETIME) {
            lores.add(SELECTED + "终身");
        } else {
            lores.add(NOT_SELECTED + "终身");
        }
        lores.add(" ");
        lores.add("§8此设置在所有大厅间同步");
        lores.add(" ");
        lores.add("§8排行榜的数据存在缓存，因此不会实时更新");
        lores.add(" ");
        lores.add("§e左键/右键点击更改！");
        this.item = new ItemBuilder(Material.WATCH).name(ColorUtil.color("§a时间")).lore(lores).build();
        this.meta = this.item.getItemMeta();
        this.item.setItemMeta(this.meta);
        playClickSound(player);
        return this.item;
    }
  
    public ItemStack View(Player player) {
        List<String> lores = new ArrayList<>();
        lores.add(" ");
        if (CacheData.VIEW.get(player) == ViewCategory.TOP) {
            lores.add(SELECTED + "排行榜");
        } else {
            lores.add(NOT_SELECTED + "排行榜");
        }
        if (CacheData.VIEW.get(player) == ViewCategory.AROUND) {
            lores.add(SELECTED + "周围");
        } else {
            lores.add(NOT_SELECTED + "周围");
        }
        lores.add(" ");
        lores.add("§8此设置在所有大厅间同步");
        lores.add(" ");
        lores.add("§8排行榜的数据存在缓存，因此不会实时更新");
        lores.add(" ");
        lores.add("§e左键/右键点击更改！");
        this.item = new ItemBuilder(Material.LADDER).name(ColorUtil.color("§a视图")).lore(lores).build();
        this.meta = this.item.getItemMeta();
        this.item.setItemMeta(this.meta);
        playClickSound(player);
        return this.item;
    }
  
    public ItemStack PlayerType(Player player) {
        List<String> lores = new ArrayList<>();
        lores.add(" ");
        lores.add("§a➟ §7全部");
        lores.add(" ");
        lores.add("§8此设置在所有大厅间同步");
        lores.add(" ");
        lores.add("§8排行榜的数据存在缓存，因此不会实时更新");
        lores.add(" ");
        lores.add("§e左键/右键点击更改！");
        this.item = new ItemBuilder(Material.SKULL_ITEM).name(ColorUtil.color("§a玩家")).lore(lores).build();
        this.meta = this.item.getItemMeta();
        this.item.setItemMeta(this.meta);
        playClickSound(player);
        return this.item;
    }
  
    public ItemStack Alignment(Player player) {
        List<String> lores = new ArrayList<>();
        lores.add("  ");
        if (CacheData.ALIGNMENT.get(player) == AlignmentCategory.CENTER) {
            lores.add(SELECTED + "居中");
        } else {
            lores.add(NOT_SELECTED + "居中");
        }
        if (CacheData.ALIGNMENT.get(player) == AlignmentCategory.BLOCK) {
            lores.add(SELECTED + "侧边");
        } else {
            lores.add(NOT_SELECTED + "侧边");
        }
        lores.add(" ");
        lores.add(" §c侧边对齐方式在使用原版");
        lores.add(" §cMinecraft字体时显示效果最佳");
        lores.add(" ");
        lores.add("§8此设置在所有大厅间同步");
        lores.add(" ");
        lores.add("§8排行榜的数据存在缓存，因此不会实时更新");
        lores.add(" ");
        lores.add("§e左键/右键点击更改！");
        this.item = new ItemBuilder(Material.ITEM_FRAME).name(ColorUtil.color("§a文本对齐方式")).lore(lores).build();
        this.meta = this.item.getItemMeta();
        this.item.setItemMeta(this.meta);
        playClickSound(player);
        return this.item;
    }
  
    public ItemStack Confirm(Player player) {
        List<String> lores = new ArrayList<>();
        lores.add("§e点击应用更改！");
        this.item = new ItemBuilder(Material.STAINED_CLAY).name(ColorUtil.color("§a应用更改")).lore(lores).build();
        this.meta = this.item.getItemMeta();
        this.item.setItemMeta(this.meta);
        playClickSound(player);
        return this.item;
    }
  
    public ItemStack Cancel(Player player) {
        List<String> lores = new ArrayList<>();
        lores.add("§e关闭菜单并放弃更改！");
        this.item = new ItemBuilder(Material.STAINED_CLAY).name(ColorUtil.color("§c放弃更改")).lore(lores).build();
        this.meta = this.item.getItemMeta();
        this.item.setItemMeta(this.meta);
        playClickSound(player);
        return this.item;
    }
}
