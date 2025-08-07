package me.rin.leaderboard.gui;

import me.rin.leaderboard.LeaderBoard;
import me.rin.leaderboard.api.CacheData;
import me.rin.leaderboard.api.category.TimeCategory;
import me.rin.leaderboard.api.category.mode.BedWarsCategory;
import me.rin.leaderboard.api.category.mode.MegaWallsCategory;
import me.rin.leaderboard.database.SQLTool;
import me.rin.leaderboard.gui.button.Buttons;
import java.util.HashMap;
import java.util.UUID;

import me.rin.leaderboard.gui.button.type.BedWarsLores;
import me.rin.leaderboard.gui.button.type.DefaultLore;
import me.rin.leaderboard.gui.button.type.MegaWallsLores;
import me.rin.leaderboard.utils.chat.CC;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class Menu implements Listener {

  private final HashMap<Player, Long> lastClickTimes = new HashMap<>();

  String title = CC.translate("&8排行榜设置");

  String type = LeaderBoard.getInstance().getConfig().getString("type");
  
  private final Inventory inv = Bukkit.createInventory(null, 45, this.title);
  
  public void openMenu(Player player) {
    UUID uuid = player.getUniqueId();

    if (type.equalsIgnoreCase("BedWars")) {
      CacheData.MODE.put(player, String.valueOf(BedWarsCategory.valueOf(SQLTool.get(uuid, "mode"))));
    } else if (type.equalsIgnoreCase("MegaWalls")) {
      CacheData.MODE.put(player, String.valueOf(MegaWallsCategory.valueOf(SQLTool.get(uuid, "mode"))));
    }

    CacheData.TIME.put(player, TimeCategory.valueOf(SQLTool.get(uuid, "time")));
    CacheData.VIEW.put(player, ViewCategory.valueOf(SQLTool.get(uuid, "view")));
    CacheData.ALIGNMENT.put(player, AlignmentCategory.valueOf(SQLTool.get(uuid, "alignment")));
    CacheData.ISDISCARD.put(player, Boolean.valueOf(false));
    player.playSound(player.getLocation(), Sound.CLICK, 1.0F, 2.0F);
    init(player);
  }
  
  public void init(Player player) {
    this.inv.setItem(11, (new Buttons()).Modes(player));
    this.inv.setItem(12, (new Buttons()).Time(player));
    this.inv.setItem(13, (new Buttons()).View(player));
    this.inv.setItem(14, (new Buttons()).PlayerType(player));
    this.inv.setItem(15, (new Buttons()).Alignment(player));
    this.inv.setItem(30, (new Buttons()).Confirm(player));
    this.inv.setItem(32, (new Buttons()).Cancel(player));
    player.openInventory(this.inv);
  }
  
  @EventHandler
  public void onClick(InventoryClickEvent e) {
    Player player = (Player) e.getWhoClicked();
    UUID uuid = player.getUniqueId();
    if (e.getCurrentItem() == null) {
      return;
    }
    if (e.getCurrentItem().getItemMeta() == null) {
      return;
    }
    if (e.getCurrentItem().getItemMeta().getDisplayName() == null) {
      return;
    }
    if (!e.getInventory().getName().equals(this.title)) {
      return;
    }
    e.setCancelled(true);
    long currentTime = System.currentTimeMillis();
    if (this.lastClickTimes.containsKey(player)) {
      long lastClickTime = this.lastClickTimes.get(player).longValue();
      if (currentTime - lastClickTime < 150L)
        return;
    }
    this.lastClickTimes.put(player, currentTime);
    if (e.getSlot() == 11) {
      player.playSound(player.getLocation(), Sound.CLICK, 1.0F, 2.0F);

      //Type
      if (type.equalsIgnoreCase("BedWars")) {
        BedWarsCategory currentCategory = BedWarsCategory.valueOf(CacheData.MODE.get(player));
        if (e.isLeftClick()) {
          if (currentCategory.getID() == BedWarsCategory.getMaxId()) {
            CacheData.MODE.put(player, BedWarsCategory.getById(BedWarsCategory.getMinId()).toString());
          } else {
            int newCategoryId = currentCategory.getID() + 1;
            BedWarsCategory updatedCategory = BedWarsCategory.getById(newCategoryId);
            CacheData.MODE.put(player, String.valueOf(updatedCategory));
          }
        } else if (e.isRightClick()) {
          if (currentCategory.getID() == BedWarsCategory.getMinId()) {
            CacheData.MODE.put(player, BedWarsCategory.getById(BedWarsCategory.getMaxId()).toString());
          } else {
            int newCategoryId = currentCategory.getID() - 1;
            BedWarsCategory updatedCategory = BedWarsCategory.getById(newCategoryId);
            CacheData.MODE.put(player, String.valueOf(updatedCategory));
          }
        }
      } else if (type.equalsIgnoreCase("MegaWalls")) {
        MegaWallsCategory currentCategory = MegaWallsCategory.valueOf(CacheData.MODE.get(player));
        if (e.isLeftClick()) {
          if (currentCategory.getID() == MegaWallsCategory.getMaxId()) {
            CacheData.MODE.put(player, MegaWallsCategory.getById(MegaWallsCategory.getMinId()).toString());
          } else {
            int newCategoryId = currentCategory.getID() + 1;
            MegaWallsCategory updatedCategory = MegaWallsCategory.getById(newCategoryId);
            CacheData.MODE.put(player, String.valueOf(updatedCategory));
          }
        } else if (e.isRightClick()) {
          if (currentCategory.getID() == MegaWallsCategory.getMinId()) {
            CacheData.MODE.put(player, MegaWallsCategory.getById(MegaWallsCategory.getMaxId()).toString());
          } else {
            int newCategoryId = currentCategory.getID() - 1;
            MegaWallsCategory updatedCategory = MegaWallsCategory.getById(newCategoryId);
            CacheData.MODE.put(player, String.valueOf(updatedCategory));
          }
        }
      }


      ItemStack currentItem = e.getCurrentItem();

      if (currentItem != null) {
        ItemMeta itemMeta = currentItem.getItemMeta();
        if (itemMeta != null) {
          if (type.equalsIgnoreCase("BedWars")) {
            itemMeta.setLore(CC.translate(BedWarsLores.Mode(player)));
          } else if (type.equalsIgnoreCase("MegaWalls")) {
            itemMeta.setLore(CC.translate(MegaWallsLores.Mode(player)));
          }
          currentItem.setItemMeta(itemMeta);
        }
      }
    }
    if (e.getSlot() == 12) {
      player.playSound(player.getLocation(), Sound.CLICK, 1.0F, 2.0F);
      TimeCategory category = (TimeCategory) CacheData.TIME.get(player);
      if (category == TimeCategory.WEEKLY) {
        CacheData.TIME.put(player, TimeCategory.MONTHLY);
      } else if (category == TimeCategory.MONTHLY) {
        CacheData.TIME.put(player, TimeCategory.LIFETIME);
      } else if (category == TimeCategory.LIFETIME) {
        CacheData.TIME.put(player, TimeCategory.WEEKLY);
      }
      ItemStack currentItem = e.getCurrentItem();
      if (currentItem != null) {
        ItemMeta itemMeta = currentItem.getItemMeta();
        if (itemMeta != null) {
          itemMeta.setLore(CC.translate(DefaultLore.Time(player)));
          currentItem.setItemMeta(itemMeta);
        }
      }
    }
    if (e.getSlot() == 13) {
      player.playSound(player.getLocation(), Sound.CLICK, 1.0F, 2.0F);
      ViewCategory category = (ViewCategory) CacheData.VIEW.get(player);
      if (category == ViewCategory.TOP) {
        CacheData.VIEW.put(player, ViewCategory.AROUND);
      } else if (category == ViewCategory.AROUND) {
        CacheData.VIEW.put(player, ViewCategory.TOP);
      }
      ItemStack currentItem = e.getCurrentItem();
      if (currentItem != null) {
        ItemMeta itemMeta = currentItem.getItemMeta();
        if (itemMeta != null) {
          itemMeta.setLore(CC.translate(DefaultLore.View(player)));
          currentItem.setItemMeta(itemMeta);
        }
      }
    }
    if (e.getSlot() == 14) {
      player.playSound(player.getLocation(), Sound.CLICK, 1.0F, 2.0F);
      ItemStack currentItem = e.getCurrentItem();
      if (currentItem != null) {
        ItemMeta itemMeta = currentItem.getItemMeta();
        if (itemMeta != null) {
          itemMeta.setLore(CC.translate(DefaultLore.PlayerType(player)));
          currentItem.setItemMeta(itemMeta);
        }
      }
    }
    if (e.getSlot() == 15) {
      player.playSound(player.getLocation(), Sound.CLICK, 1.0F, 2.0F);
      AlignmentCategory category = CacheData.ALIGNMENT.get(player);
      if (category == AlignmentCategory.CENTER) {
        CacheData.ALIGNMENT.put(player, AlignmentCategory.BLOCK);
      } else if (category == AlignmentCategory.BLOCK) {
        CacheData.ALIGNMENT.put(player, AlignmentCategory.CENTER);
      }
      ItemStack currentItem = e.getCurrentItem();
      if (currentItem != null) {
        ItemMeta itemMeta = currentItem.getItemMeta();
        if (itemMeta != null) {
          itemMeta.setLore(CC.translate(DefaultLore.Alignment(player)));
          currentItem.setItemMeta(itemMeta);
        }
      }
    }
    if (e.getSlot() == 30) {

      boolean a = true;
      if (type.equalsIgnoreCase("BedWars")) {
        a = BedWarsCategory.valueOf(CacheData.MODE.get(player)) == BedWarsCategory.valueOf(SQLTool.get(uuid, "mode"));
      } else if (type.equalsIgnoreCase("MegaWalls")) {
        a = MegaWallsCategory.valueOf(CacheData.MODE.get(player)) == MegaWallsCategory.valueOf(SQLTool.get(uuid, "mode"));
      }

      if (a && CacheData.TIME.get(player) == TimeCategory.valueOf(SQLTool.get(uuid, "time")) && CacheData.ALIGNMENT.get(player) == AlignmentCategory.valueOf(SQLTool.get(uuid, "alignment")) && CacheData.VIEW.get(player) == ViewCategory.valueOf(SQLTool.get(uuid, "view"))) {
        player.sendMessage(CC.translate("&a你的设置未更改！"));
        player.closeInventory();
      } else {
        player.playSound(player.getLocation(), Sound.LEVEL_UP, 1.0F, 1.0F);
        player.sendMessage(CC.translate("&a已应用对排行榜设置的更改！"));
        CacheData.ISDISCARD.put(player, Boolean.valueOf(true));
        savePlayerData(player);
        //LeaderBoard.getHologramsManager().updateHolograms(player);
        player.closeInventory();
      }
    }
    if (e.getSlot() == 32) {
      player.playSound(player.getLocation(), Sound.ENDERMAN_TELEPORT, 1.0F, 0.0F);
      player.sendMessage(CC.translate("&c已放弃对排行榜设置的更改！"));
      CacheData.ISDISCARD.put(player, Boolean.valueOf(true));
      player.closeInventory();
    }
  }
  
  @EventHandler
  public void onClose(InventoryCloseEvent event) {
    Player player = (Player)event.getPlayer();
    UUID uuid = player.getUniqueId();
    if (player.getInventory().getTitle().equalsIgnoreCase(this.title)) {
      return;
    }
    if (CacheData.ISDISCARD.get(player) || CacheData.ISDISCARD.get(player) == null) {
      return;
    }

    boolean a = false;

    if (type.equalsIgnoreCase("BedWars")) {
      a = BedWarsCategory.valueOf(CacheData.MODE.get(player)) != BedWarsCategory.valueOf(SQLTool.get(uuid, "mode"));
    } else if (type.equalsIgnoreCase("MegaWalls")) {
      a = MegaWallsCategory.valueOf(CacheData.MODE.get(player)) != MegaWallsCategory.valueOf(SQLTool.get(uuid, "mode"));
    }

    if (a || CacheData.TIME.get(player) != TimeCategory.valueOf(SQLTool.get(uuid, "time")) || CacheData.ALIGNMENT.get(player) != AlignmentCategory.valueOf(SQLTool.get(uuid, "alignment")) || CacheData.VIEW.get(player) != ViewCategory.valueOf(SQLTool.get(uuid, "view"))) {
      player.playSound(player.getLocation(), Sound.LEVEL_UP, 1.0F, 1.0F);
      player.sendMessage(CC.translate("&a已应用对排行榜设置的更改！"));
      savePlayerData(player);
      //LeaderBoard.getHologramsManager().updateHolograms(player);
      LeaderBoard.getPlayerManager().get(player).getHolograms().update();
    } 
  }
  
  public void savePlayerData(Player player) {
    UUID uuid = player.getUniqueId();
    SQLTool.update(uuid, "mode", String.valueOf(CacheData.MODE.get(player)));
    SQLTool.update(uuid, "time", String.valueOf(CacheData.TIME.get(player)));
    SQLTool.update(uuid, "view", String.valueOf(CacheData.VIEW.get(player)));
    SQLTool.update(uuid, "alignment", String.valueOf(CacheData.ALIGNMENT.get(player)));
  }
  
}
