package cn.cyanbukkit.funnyArenaPixelList.gui;


import cn.cyanbukkit.funnyArenaPixelList.FunnyArenaPixelList;
import cn.cyanbukkit.funnyArenaPixelList.category.AlignmentCategory;
import cn.cyanbukkit.funnyArenaPixelList.category.Mode;
import cn.cyanbukkit.funnyArenaPixelList.category.TimeCategory;
import cn.cyanbukkit.funnyArenaPixelList.category.ViewCategory;
import cn.cyanbukkit.funnyArenaPixelList.database.CacheData;
import cn.cyanbukkit.funnyArenaPixelList.gui.button.Buttons;
import cn.cyanbukkit.funnyArenaPixelList.gui.button.Lores;
import cn.cyanbukkit.funnyArenaPixelList.utils.ColorUtil;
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

import java.util.HashMap;
import java.util.UUID;

public class Menu implements Listener {
    private final HashMap<Player, Long> lastClickTimes = new HashMap<>();

    String title = ColorUtil.color("&8排行榜设置");

    private final Inventory inv = Bukkit.createInventory(null, 45, this.title);

    public void openMenu(Player player) {
        UUID uuid = player.getUniqueId();
        Mode currentMode = Mode.getByName(FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "mode"));
        CacheData.MODE.put(player, currentMode);
        CacheData.TIME.put(player, TimeCategory.valueOf(FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "time")));
        CacheData.VIEW.put(player, ViewCategory.valueOf(FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "view")));
        CacheData.ALIGNMENT.put(player, AlignmentCategory.valueOf(FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "alignment")));
        CacheData.ISDISCARD.put(player, Boolean.FALSE);
        player.playSound(player.getLocation(), Sound.CHICKEN_EGG_POP, 1.0F, 2.0F);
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
            long lastClickTime = this.lastClickTimes.get(player);
            if (currentTime - lastClickTime < 150L) {
                return;
            }
        }
        this.lastClickTimes.put(player, currentTime);
        if (e.getSlot() == 11) {
            player.playSound(player.getLocation(), Sound.CHICKEN_EGG_POP, 1.0F, 2.0F);
            Mode currentMode = (Mode) CacheData.MODE.get(player);
            if (e.isLeftClick()) {
                if (currentMode.getId() == Mode.getMaxId()) {
                    CacheData.MODE.put(player, Mode.getById(Mode.getMinId()));
                } else {
                    Mode updatedMode = Mode.getById(currentMode.getId() + 1);
                    CacheData.MODE.put(player, updatedMode);
                }
            } else if (e.isRightClick()) {
                if (currentMode.getId() == Mode.getMinId()) {
                    CacheData.MODE.put(player, Mode.getById(Mode.getMaxId()));
                } else {
                    Mode updatedMode = Mode.getById(currentMode.getId() - 1);
                    CacheData.MODE.put(player, updatedMode);
                }
            }
            ItemStack currentItem = e.getCurrentItem();
            if (currentItem != null) {
                ItemMeta itemMeta = currentItem.getItemMeta();
                if (itemMeta != null) {
                    itemMeta.setLore(ColorUtil.color(Lores.Mode(player)));
                    currentItem.setItemMeta(itemMeta);
                }
            }
            FunnyArenaPixelList.instance.getHologramsManager().updateHolograms(player);
        }
        if (e.getSlot() == 12) {
            player.playSound(player.getLocation(), Sound.CLICK, 1.0F, 2.0F);
            TimeCategory category = CacheData.TIME.get(player);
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
                    itemMeta.setLore(ColorUtil.color(Lores.Time(player)));
                    currentItem.setItemMeta(itemMeta);
                }
            }
            FunnyArenaPixelList.instance.getHologramsManager().updateHolograms(player);
        }
        if (e.getSlot() == 13) {
            player.playSound(player.getLocation(), Sound.CLICK, 1.0F, 2.0F);
            ViewCategory category = CacheData.VIEW.get(player);
            if (category == ViewCategory.TOP) {
                CacheData.VIEW.put(player, ViewCategory.AROUND);
            } else if (category == ViewCategory.AROUND) {
                CacheData.VIEW.put(player, ViewCategory.TOP);
            }
            ItemStack currentItem = e.getCurrentItem();
            if (currentItem != null) {
                ItemMeta itemMeta = currentItem.getItemMeta();
                if (itemMeta != null) {
                    itemMeta.setLore(ColorUtil.color(Lores.View(player)));
                    currentItem.setItemMeta(itemMeta);
                }
            }
            FunnyArenaPixelList.instance.getHologramsManager().updateHolograms(player);
        }
        if (e.getSlot() == 14) {
            player.playSound(player.getLocation(), Sound.CLICK, 1.0F, 2.0F);
            ItemStack currentItem = e.getCurrentItem();
            if (currentItem != null) {
                ItemMeta itemMeta = currentItem.getItemMeta();
                if (itemMeta != null) {
                    itemMeta.setLore(ColorUtil.color(Lores.PlayerType(player)));
                    currentItem.setItemMeta(itemMeta);
                }
            }
            FunnyArenaPixelList.instance.getHologramsManager().updateHolograms(player);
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
                    itemMeta.setLore(ColorUtil.color(Lores.Alignment(player)));
                    currentItem.setItemMeta(itemMeta);
                }
            }
            FunnyArenaPixelList.instance.getHologramsManager().updateHolograms(player);
        }
        if (e.getSlot() == 30) {
            Mode currentMode = (Mode) CacheData.MODE.get(player);
            String savedMode = FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "mode");
            if (currentMode.getName().equals(savedMode) &&
                CacheData.TIME.get(player) == TimeCategory.valueOf(FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "time")) &&
                CacheData.ALIGNMENT.get(player) == AlignmentCategory.valueOf(FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "alignment")) &&
                CacheData.VIEW.get(player) == ViewCategory.valueOf(FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "view"))) {
                player.sendMessage(ColorUtil.color("&a你的设置未更改！"));
                player.closeInventory();
            } else {
                player.playSound(player.getLocation(), Sound.LEVEL_UP, 1.0F, 3.0F);
                player.sendMessage(ColorUtil.color("&a已应用对排行榜设置的更改！"));
                CacheData.ISDISCARD.put(player, Boolean.TRUE);
                savePlayerData(player);
                FunnyArenaPixelList.instance.getHologramsManager().updateHolograms(player);
                player.closeInventory();
            }
        }
        if (e.getSlot() == 32) {
            player.playSound(player.getLocation(), Sound.ANVIL_BREAK, 1.0F, 0.0F);
            player.sendMessage(ColorUtil.color("&c已放弃对排行榜设置的更改！"));
            CacheData.ISDISCARD.put(player, Boolean.TRUE);
            player.closeInventory();
        }
    }

    @EventHandler
    public void onClose(InventoryCloseEvent event) {
        Player player = (Player) event.getPlayer();
        UUID uuid = player.getUniqueId();
        if (player.getInventory().getTitle().equalsIgnoreCase(this.title)) {
            return;
        }
        if (CacheData.ISDISCARD.containsKey(player) && CacheData.ISDISCARD.get(player)) {
            return;
        }
        Mode currentMode = (Mode) CacheData.MODE.get(player);
        String savedMode = FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "mode");
        if (!currentMode.getName().equals(savedMode) ||
            CacheData.TIME.get(player) != TimeCategory.valueOf(FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "time")) ||
            CacheData.ALIGNMENT.get(player) != AlignmentCategory.valueOf(FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "alignment")) ||
            CacheData.VIEW.get(player) != ViewCategory.valueOf(FunnyArenaPixelList.instance.getData().getPlayerData(uuid, "view"))) {
            player.playSound(player.getLocation(), Sound.LEVEL_UP, 1.0F, 1.0F);
            player.sendMessage(ColorUtil.color("&a已应用对排行榜设置的更改！"));
            savePlayerData(player);
            FunnyArenaPixelList.instance.getHologramsManager().updateHolograms(player);
        }
    }

    public void savePlayerData(Player player) {
        UUID uuid = player.getUniqueId();
        Mode currentMode = (Mode) CacheData.MODE.get(player);
        FunnyArenaPixelList.instance.getData().updatePlayerData(uuid, "mode", currentMode.getName());
        FunnyArenaPixelList.instance.getData().updatePlayerData(uuid, "time", String.valueOf(CacheData.TIME.get(player)));
        FunnyArenaPixelList.instance.getData().updatePlayerData(uuid, "view", String.valueOf(CacheData.VIEW.get(player)));
        FunnyArenaPixelList.instance.getData().updatePlayerData(uuid, "alignment", String.valueOf(CacheData.ALIGNMENT.get(player)));
    }
}
