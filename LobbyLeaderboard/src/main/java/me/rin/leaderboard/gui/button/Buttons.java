package me.rin.leaderboard.gui.button;

import me.rin.leaderboard.LeaderBoard;
import me.rin.leaderboard.gui.button.type.BedWarsLores;
import me.rin.leaderboard.gui.button.type.DefaultLore;
import me.rin.leaderboard.gui.button.type.MegaWallsLores;
import me.rin.leaderboard.utils.ItemBuilder;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class Buttons {
  ItemMeta meta;
  
  ItemStack item;
  
  public ItemStack Modes(Player player) {
    String category = LeaderBoard.getInstance().getConfig().getString("type");
    if (category.equalsIgnoreCase("BedWars")) {
      this.item = (new ItemBuilder(Material.BED)).name("&a模式").lore(BedWarsLores.Mode(player)).build();
      this.meta = this.item.getItemMeta();
      this.item.setItemMeta(this.meta);
    } else if (category.equalsIgnoreCase("MegaWalls")) {
      this.item = (new ItemBuilder(Material.SOUL_SAND)).name("&a职业").lore(MegaWallsLores.Mode(player)).build();
      this.meta = this.item.getItemMeta();
      this.item.setItemMeta(this.meta);
    } else {
      this.item = (new ItemBuilder(Material.BARRIER)).name("&a未知的类别").lore("&c请联系管理员修复").build();
      this.meta = this.item.getItemMeta();
      this.item.setItemMeta(this.meta);
    }
    return this.item;
  }
  
  public ItemStack Time(Player player) {
    this.item = (new ItemBuilder(Material.WATCH)).name("&a时间").lore(DefaultLore.Time(player)).build();
    this.meta = this.item.getItemMeta();
    this.item.setItemMeta(this.meta);
    return this.item;
  }
  
  public ItemStack View(Player player) {
    this.item = (new ItemBuilder(Material.LADDER)).name("&a视图").lore(DefaultLore.View(player)).build();
    this.meta = this.item.getItemMeta();
    this.item.setItemMeta(this.meta);
    return this.item;
  }
  
  public ItemStack PlayerType(Player player) {
    this.item = (new ItemBuilder(Material.SKULL_ITEM)).name("&a玩家").lore(DefaultLore.PlayerType(player)).build();
    this.meta = this.item.getItemMeta();
    this.item.setItemMeta(this.meta);
    return this.item;
  }
  
  public ItemStack Alignment(Player player) {
    this.item = (new ItemBuilder(Material.ITEM_FRAME)).name("&a文本对齐方式").lore(DefaultLore.Alignment(player)).build();
    this.meta = this.item.getItemMeta();
    this.item.setItemMeta(this.meta);
    return this.item;
  }
  
  public ItemStack Confirm(Player player) {
    List<String> lores = new ArrayList<>();
    lores.add("&e点击应用更改！");
    this.item = (new ItemBuilder(Material.STAINED_CLAY)).durability(13).name("&a应用更改").lore(lores).build();
    this.meta = this.item.getItemMeta();
    this.item.setItemMeta(this.meta);
    return this.item;
  }
  
  public ItemStack Cancel(Player player) {
    List<String> lores = new ArrayList<>();
    lores.add("&e关闭菜单并放弃更改！");
    this.item = (new ItemBuilder(Material.STAINED_CLAY)).durability(14).name("&c放弃更改").lore(lores).build();
    this.meta = this.item.getItemMeta();
    this.item.setItemMeta(this.meta);
    return this.item;
  }
}
