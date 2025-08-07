//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package eu.decentsoftware.holograms.api.holograms;

import com.google.common.collect.ImmutableList;
import eu.decentsoftware.holograms.api.DecentHolograms;
import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import eu.decentsoftware.holograms.api.Settings;
import eu.decentsoftware.holograms.api.actions.Action;
import eu.decentsoftware.holograms.api.actions.ClickType;
import eu.decentsoftware.holograms.api.holograms.enums.EnumFlag;
import eu.decentsoftware.holograms.api.holograms.objects.UpdatingHologramObject;
import eu.decentsoftware.holograms.api.utils.DExecutor;
import eu.decentsoftware.holograms.api.utils.collection.DList;
import eu.decentsoftware.holograms.api.utils.config.FileConfig;
import eu.decentsoftware.holograms.api.utils.event.EventFactory;
import eu.decentsoftware.holograms.api.utils.exception.LocationParseException;
import eu.decentsoftware.holograms.api.utils.location.LocationUtils;
import eu.decentsoftware.holograms.api.utils.reflect.Version;
import eu.decentsoftware.holograms.api.utils.scheduler.S;
import eu.decentsoftware.holograms.api.utils.tick.ITicked;
import java.io.File;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;
import lombok.NonNull;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class Hologram extends UpdatingHologramObject implements ITicked {
    private static final DecentHolograms DECENT_HOLOGRAMS = DecentHologramsAPI.get();
    private static final @NonNull Map<String, Hologram> CACHED_HOLOGRAMS = new ConcurrentHashMap();
    protected final Lock lock;
    protected final Object visibilityMutex;
    protected final @NonNull String name;
    protected boolean saveToFile;
    protected final @Nullable FileConfig config;
    protected final @NonNull Map<UUID, Integer> viewerPages;
    protected final @NonNull Set<UUID> hidePlayers;
    protected final @NonNull Set<UUID> showPlayers;
    protected boolean defaultVisibleState;
    protected final @NonNull DList<HologramPage> pages;
    protected boolean downOrigin;
    protected boolean alwaysFacePlayer;
    private final @NonNull AtomicInteger tickCounter;

    public static Hologram getCachedHologram(@NonNull String name) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        } else {
            return (Hologram)CACHED_HOLOGRAMS.get(name);
        }
    }

    @Contract(
        pure = true
    )
    public static @NonNull Set<String> getCachedHologramNames() {
        return CACHED_HOLOGRAMS.keySet();
    }

    @Contract(
        pure = true
    )
    public static @NonNull Collection<Hologram> getCachedHolograms() {
        return CACHED_HOLOGRAMS.values();
    }

    public static @NonNull Hologram fromFile(@NotNull String filePath) throws LocationParseException, IllegalArgumentException {
        FileConfig config = new FileConfig(DECENT_HOLOGRAMS.getPlugin(), "holograms/" + filePath);
        String fileName = (new File(filePath)).getName();
        String name;
        if (fileName.toLowerCase().startsWith("hologram_") && fileName.length() > "hologram_".length()) {
            name = fileName.substring("hologram_".length(), fileName.length() - 4);
        } else {
            name = fileName.substring(0, fileName.length() - 4);
        }

        if (name != null && !name.isEmpty()) {
            if (getCachedHologramNames().contains(name)) {
                throw new IllegalArgumentException("Hologram with name '" + name + "' already exists.");
            } else {
                String locationString = config.getString("location");
                Location location = LocationUtils.asLocationE(locationString);
                boolean enabled = true;
                if (config.isBoolean("enabled")) {
                    enabled = config.getBoolean("enabled");
                }

                Hologram hologram = new Hologram(name, location, config, enabled);
                if (config.isString("permission")) {
                    hologram.setPermission(config.getString("permission"));
                }

                hologram.setDisplayRange(config.getInt("display-range", Settings.DEFAULT_DISPLAY_RANGE));
                hologram.setUpdateRange(config.getInt("update-range", Settings.DEFAULT_UPDATE_RANGE));
                hologram.setUpdateInterval(config.getInt("update-interval", Settings.DEFAULT_UPDATE_INTERVAL));
                hologram.addFlags((EnumFlag[])config.getStringList("flags").stream().map(EnumFlag::valueOf).toArray((x$0) -> {
                    return new EnumFlag[x$0];
                }));
                if (config.isBoolean("down-origin")) {
                    hologram.setDownOrigin(config.getBoolean("down-origin", Settings.DEFAULT_DOWN_ORIGIN));
                }

                if (!config.contains("pages") && config.contains("lines")) {
                    HologramPage page = hologram.getPage(0);
                    Set<String> keysLines = config.getConfigurationSection("lines").getKeys(false);

                    for(int j = 1; j <= keysLines.size(); ++j) {
                        String path = "lines." + j;
                        HologramLine line = HologramLine.fromFile(config.getConfigurationSection(path), page, page.getNextLineLocation());
                        page.addLine(line);
                    }

                    config.set("lines", (Object)null);
                    hologram.save();
                    return hologram;
                } else {
                    boolean firstPage = true;
                    Iterator var9 = config.getMapList("pages").iterator();

                    while(true) {
                        Map map;
                        HologramPage page;
                        do {
                            if (!var9.hasNext()) {
                                hologram.setFacing((float)config.getDouble("facing", 0.0));
                                return hologram;
                            }

                            map = (Map)var9.next();
                            if (firstPage) {
                                page = hologram.getPage(0);
                                firstPage = false;
                            } else {
                                page = hologram.addPage();
                            }

                            if (map.containsKey("actions")) {
                                Map<String, List<String>> actionsMap = (Map)map.get("actions");
                                ClickType[] var13 = ClickType.values();
                                int var14 = var13.length;

                                for(int var15 = 0; var15 < var14; ++var15) {
                                    ClickType clickType = var13[var15];
                                    if (actionsMap.containsKey(clickType.name())) {
                                        List<String> clickTypeActions = (List)actionsMap.get(clickType.name());
                                        Iterator var18 = clickTypeActions.iterator();

                                        while(var18.hasNext()) {
                                            String clickTypeAction = (String)var18.next();

                                            try {
                                                page.addAction(clickType, new Action(clickTypeAction));
                                            } catch (Exception var21) {
                                                Exception e = var21;
                                                DECENT_HOLOGRAMS.getPlugin().getLogger().warning(String.format("Failed to parse action '%s' for hologram '%s' at page %s! Skipping...", clickTypeAction, hologram.getName(), page.getIndex()));
                                                e.printStackTrace();
                                            }
                                        }
                                    }
                                }
                            }
                        } while(!map.containsKey("lines"));

                        Iterator var26 = ((List)map.get("lines")).iterator();

                        while(var26.hasNext()) {
                            Map<?, ?> lineMap = (Map)var26.next();
                            Map<String, Object> values = null;

                            try {
                                values = lineMap;
                            } catch (Exception var22) {
                            }

                            if (values != null) {
                                HologramLine line = HologramLine.fromMap(values, page, page.getNextLineLocation());
                                page.addLine(line);
                            }
                        }
                    }
                }
            }
        } else {
            throw new IllegalArgumentException("Hologram name cannot be null or empty.");
        }
    }

    public Hologram(@NonNull String name, @NonNull Location location) {
        this(name, location, true);
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        } else if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
    }

    public Hologram(@NonNull String name, @NonNull Location location, boolean saveToFile) {
        this(name, location, saveToFile ? new FileConfig(DECENT_HOLOGRAMS.getPlugin(), String.format("holograms/%s.yml", name)) : null);
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        } else if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
    }

    public Hologram(@NonNull String name, @NonNull Location location, @Nullable FileConfig config) {
        this(name, location, config, true);
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        } else if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
    }

    public Hologram(@NonNull String name, @NonNull Location location, @Nullable FileConfig config, boolean enabled) {
        super(location);
        this.lock = new ReentrantLock();
        this.visibilityMutex = new Object();
        this.viewerPages = new ConcurrentHashMap();
        this.hidePlayers = Collections.synchronizedSet(new HashSet());
        this.showPlayers = Collections.synchronizedSet(new HashSet());
        this.defaultVisibleState = true;
        this.pages = new DList();
        this.downOrigin = Settings.DEFAULT_DOWN_ORIGIN;
        this.alwaysFacePlayer = false;
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        } else if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        } else {
            this.name = name;
            this.config = config;
            this.enabled = enabled;
            this.saveToFile = this.config != null;
            this.tickCounter = new AtomicInteger();
            this.addPage();
            this.register();
            CACHED_HOLOGRAMS.put(this.name, this);
        }
    }

    public String getId() {
        return this.getName();
    }

    public long getInterval() {
        return 1L;
    }

    public void tick() {
        if (this.tickCounter.get() == this.getUpdateInterval()) {
            this.tickCounter.set(1);
            this.updateAll();
        } else {
            this.tickCounter.incrementAndGet();
            this.updateAnimationsAll();
        }
    }

    public String toString() {
        return this.getClass().getName() + "{name=" + this.getName() + ", enabled=" + this.isEnabled() + "} " + super.toString();
    }

    public void delete() {
        super.delete();
        if (this.config != null) {
            this.config.delete();
        }

    }

    public void destroy() {
        this.disable(DisableCause.API);
        this.viewerPages.clear();
        DECENT_HOLOGRAMS.getHologramManager().removeHologram(this.getName());
        CACHED_HOLOGRAMS.remove(this.getName());
    }

    public void enable() {
        synchronized(this.visibilityMutex) {
            super.enable();
            this.showAll();
            this.register();
        }
    }

    public void disable(@NonNull DisableCause cause) {
        if (cause == null) {
            throw new NullPointerException("cause is marked non-null but is null");
        } else {
            synchronized(this.visibilityMutex) {
                this.unregister();
                this.hideAll();
                super.disable(cause);
            }
        }
    }

    public void setFacing(float facing) {
        float prev = this.facing;
        super.setFacing(facing);
        Iterator var3 = this.pages.iterator();

        while(var3.hasNext()) {
            HologramPage page = (HologramPage)var3.next();
            page.getLines().forEach((line) -> {
                if (line.getFacing() == prev) {
                    line.setFacing(facing);
                }

                page.realignLines();
            });
        }

    }

    public void setLocation(@NonNull Location location) {
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        } else {
            super.setLocation(location);
        }
    }

    public int size() {
        return this.pages.size();
    }

    public boolean save() {
        if (!this.saveToFile) {
            return true;
        } else {
            DExecutor.execute(() -> {
                try {
                    this.lock.tryLock(250L, TimeUnit.MILLISECONDS);
                    this.config.set("location", LocationUtils.asString(this.getLocation(), false));
                    this.config.set("enabled", this.isEnabled());
                    this.config.set("permission", this.permission != null && !this.permission.isEmpty() ? this.permission : null);
                    this.config.set("flags", this.flags.isEmpty() ? null : this.flags.stream().map(Enum::name).collect(Collectors.toList()));
                    this.config.set("display-range", this.displayRange);
                    this.config.set("update-range", this.updateRange);
                    this.config.set("update-interval", this.updateInterval);
                    this.config.set("facing", this.facing);
                    this.config.set("down-origin", this.downOrigin);
                    this.config.set("pages", this.pages.stream().map(HologramPage::serializeToMap).collect(Collectors.toList()));
                    this.config.saveData();
                    this.config.reload();
                } catch (InterruptedException var5) {
                } finally {
                    this.lock.unlock();
                }

            });
            return true;
        }
    }

    public Hologram clone(@NonNull String name, @NonNull Location location, boolean temp) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        } else if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        } else {
            Hologram hologram = new Hologram(name, location.clone(), !temp);
            hologram.setDownOrigin(this.isDownOrigin());
            hologram.setPermission(this.getPermission());
            hologram.setFacing(this.getFacing());
            hologram.setDisplayRange(this.getDisplayRange());
            hologram.setUpdateRange(this.getUpdateRange());
            hologram.setUpdateInterval(this.getUpdateInterval());
            hologram.addFlags((EnumFlag[])this.getFlags().toArray(new EnumFlag[0]));
            hologram.setDefaultVisibleState(this.isDefaultVisibleState());
            hologram.showPlayers.addAll(this.showPlayers);
            hologram.hidePlayers.addAll(this.hidePlayers);

            for(int i = 0; i < this.size(); ++i) {
                HologramPage page = this.getPage(i);
                HologramPage clonePage = page.clone(hologram, i);
                if (hologram.pages.size() > i) {
                    hologram.pages.set(i, clonePage);
                } else {
                    hologram.pages.add(clonePage);
                }
            }

            return hologram;
        }
    }

    public boolean onClick(@NonNull Player player, int entityId, @NonNull ClickType clickType) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        } else if (clickType == null) {
            throw new NullPointerException("clickType is marked non-null but is null");
        } else if (this.hasFlag(EnumFlag.DISABLE_ACTIONS)) {
            return false;
        } else {
            HologramPage page = this.getPage(player);
            if (page != null && page.hasEntity(entityId) && EventFactory.handleHologramInteractEvent(player, this, page, clickType, entityId)) {
                page.executeActions(player, clickType);
                return true;
            } else {
                return false;
            }
        }
    }

    public void onQuit(@NonNull Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        } else {
            this.hide(player);
            this.removeShowPlayer(player);
            this.removeHidePlayer(player);
            this.viewerPages.remove(player.getUniqueId());
        }
    }

    public void setDefaultVisibleState(boolean state) {
        this.defaultVisibleState = state;
    }

    public boolean isVisibleState() {
        return this.defaultVisibleState;
    }

    public void setHidePlayer(@NonNull Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        } else {
            UUID uniqueId = player.getUniqueId();
            if (!this.hidePlayers.contains(uniqueId)) {
                this.hidePlayers.add(player.getUniqueId());
            }

        }
    }

    public void removeHidePlayer(@NonNull Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        } else {
            UUID uniqueId = player.getUniqueId();
            this.hidePlayers.remove(uniqueId);
        }
    }

    public boolean isHideState(@NonNull Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        } else {
            return this.hidePlayers.contains(player.getUniqueId());
        }
    }

    public void setShowPlayer(@NonNull Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        } else {
            UUID uniqueId = player.getUniqueId();
            if (!this.showPlayers.contains(uniqueId)) {
                this.showPlayers.add(player.getUniqueId());
            }

        }
    }

    public void removeShowPlayer(@NonNull Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        } else {
            UUID uniqueId = player.getUniqueId();
            this.showPlayers.remove(uniqueId);
        }
    }

    public boolean isShowState(@NonNull Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        } else {
            return this.showPlayers.contains(player.getUniqueId());
        }
    }

    public boolean show(@NonNull Player player, int pageIndex) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        } else {
            synchronized(this.visibilityMutex) {
                if (this.isDisabled() || this.isHideState(player) || !this.isDefaultVisibleState() && !this.isShowState(player)) {
                    return false;
                } else {
                    HologramPage page = this.getPage(pageIndex);
                    if (page != null && page.size() > 0 && this.canShow(player) && this.isInDisplayRange(player)) {
                        if (this.isVisible(player)) {
                            this.hide(player);
                        }

                        if (Version.after(8)) {
                            this.showPageTo(player, page, pageIndex);
                        } else {
                            S.sync(() -> {
                                this.showPageTo(player, page, pageIndex);
                            }, 0L);
                        }

                        return true;
                    } else {
                        return false;
                    }
                }
            }
        }
    }

    private void showPageTo(@NonNull Player player, @NonNull HologramPage page, int pageIndex) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        } else if (page == null) {
            throw new NullPointerException("page is marked non-null but is null");
        } else {
            page.getLines().forEach((line) -> {
                line.show(new Player[]{player});
            });
            this.viewerPages.put(player.getUniqueId(), pageIndex);
            this.viewers.add(player.getUniqueId());
        }
    }

    public void showAll() {
        synchronized(this.visibilityMutex) {
            if (this.isEnabled()) {
                Bukkit.getOnlinePlayers().forEach((player) -> {
                    this.show(player, this.getPlayerPage(player));
                });
            }

        }
    }

    public void update(@NonNull Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        } else {
            synchronized(this.visibilityMutex) {
                if (!this.hasFlag(EnumFlag.DISABLE_UPDATING) && this.isVisible(player) && this.isInUpdateRange(player) && !this.isHideState(player)) {
                    HologramPage page = this.getPage(player);
                    if (page != null) {
                        page.getLines().forEach((line) -> {
                            line.update(new Player[]{player});
                        });
                    }

                }
            }
        }
    }

    public void updateAll() {
        synchronized(this.visibilityMutex) {
            if (this.isEnabled() && !this.hasFlag(EnumFlag.DISABLE_UPDATING)) {
                this.getViewerPlayers().forEach(this::update);
            }

        }
    }

    public void updateAnimations(@NonNull Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        } else {
            synchronized(this.visibilityMutex) {
                if (!this.hasFlag(EnumFlag.DISABLE_ANIMATIONS) && this.isVisible(player) && this.isInUpdateRange(player) && !this.isHideState(player)) {
                    HologramPage page = this.getPage(player);
                    if (page != null) {
                        page.getLines().forEach((line) -> {
                            line.updateAnimations(new Player[]{player});
                        });
                    }

                }
            }
        }
    }

    public void updateAnimationsAll() {
        synchronized(this.visibilityMutex) {
            if (this.isEnabled() && !this.hasFlag(EnumFlag.DISABLE_ANIMATIONS)) {
                this.getViewerPlayers().forEach(this::updateAnimations);
            }

        }
    }

    public void hide(@NonNull Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        } else {
            synchronized(this.visibilityMutex) {
                if (this.isVisible(player)) {
                    HologramPage page = this.getPage(player);
                    if (page != null) {
                        page.getLines().forEach((line) -> {
                            line.hide(new Player[]{player});
                        });
                    }

                    this.viewers.remove(player.getUniqueId());
                }

            }
        }
    }

    public void hideAll() {
        synchronized(this.visibilityMutex) {
            if (this.isEnabled()) {
                this.getViewerPlayers().forEach(this::hide);
            }

        }
    }

    public boolean isInDisplayRange(@NonNull Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        } else {
            try {
                if (player != null && player.getWorld().equals(this.location.getWorld())) {
                    return player.getLocation().distanceSquared(this.location) <= (double)(this.displayRange * this.displayRange);
                }
            } catch (Exception var3) {
            }

            return false;
        }
    }

    public boolean isInUpdateRange(@NonNull Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        } else {
            try {
                if (player != null && player.getWorld().equals(this.location.getWorld())) {
                    return player.getLocation().distanceSquared(this.location) <= (double)(this.updateRange * this.updateRange);
                }
            } catch (Exception var3) {
            }

            return false;
        }
    }

    public void setDownOrigin(boolean downOrigin) {
        this.downOrigin = downOrigin;
    }

    public int getPlayerPage(@NonNull Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        } else {
            return (Integer)this.viewerPages.getOrDefault(player.getUniqueId(), 0);
        }
    }

    public Set<Player> getViewerPlayers(int pageIndex) {
        Set<Player> players = new HashSet();
        this.viewerPages.forEach((uuid, integer) -> {
            if (integer == pageIndex) {
                players.add(Bukkit.getPlayer(uuid));
            }

        });
        return players;
    }

    public void realignLines() {
        Iterator var1 = this.pages.iterator();

        while(var1.hasNext()) {
            HologramPage page = (HologramPage)var1.next();
            page.realignLines();
        }

    }

    public HologramPage addPage() {
        HologramPage page = new HologramPage(this, this.pages.size());
        this.pages.add(page);
        return page;
    }

    public HologramPage insertPage(int index) {
        if (index >= 0 && index <= this.size()) {
            HologramPage page = new HologramPage(this, index);
            this.pages.add(index, page);
            this.pages.stream().skip((long)index).forEach((p) -> {
                p.setIndex(p.getIndex() + 1);
            });
            this.viewerPages.replaceAll((uuid, integer) -> {
                return integer > index ? integer + 1 : integer;
            });
            return page;
        } else {
            return null;
        }
    }

    public HologramPage getPage(int index) {
        return index >= 0 && index < this.size() ? (HologramPage)this.pages.get(index) : null;
    }

    public HologramPage getPage(@NonNull Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        } else {
            return this.isVisible(player) ? this.getPage(this.getPlayerPage(player)) : null;
        }
    }

    public HologramPage removePage(int index) {
        if (index >= 0 && index <= this.size()) {
            HologramPage page = (HologramPage)this.pages.remove(index);
            page.getLines().forEach((rec$) -> {
                ((HologramLine)rec$).hide(new Player[0]);
            });

            for(int i = 0; i < this.pages.size(); ++i) {
                ((HologramPage)this.pages.get(i)).setIndex(i);
            }

            if (this.pages.size() > 0) {
                Iterator var6 = this.viewerPages.keySet().iterator();

                while(var6.hasNext()) {
                    UUID uuid = (UUID)var6.next();
                    int currentPage = (Integer)this.viewerPages.get(uuid);
                    if (currentPage == index) {
                        this.show(Bukkit.getPlayer(uuid), 0);
                    } else if (currentPage > index) {
                        this.viewerPages.put(uuid, currentPage - 1);
                    }
                }
            }

            return page;
        } else {
            return null;
        }
    }

    public boolean swapPages(int index1, int index2) {
        if (index1 != index2 && index1 >= 0 && index1 < this.size() && index2 >= 0 && index2 < this.size()) {
            Collections.swap(this.pages, index1, index2);
            HologramPage page1 = this.getPage(index1);
            HologramPage page2 = this.getPage(index2);
            int i = page1.getIndex();
            page1.setIndex(page2.getIndex());
            page2.setIndex(i);
            Set<Player> viewers1 = this.getViewerPlayers(index1);
            Set<Player> viewers2 = this.getViewerPlayers(index2);
            viewers1.forEach((player) -> {
                this.show(player, index2);
            });
            viewers2.forEach((player) -> {
                this.show(player, index1);
            });
            return true;
        } else {
            return false;
        }
    }

    public List<HologramPage> getPages() {
        return ImmutableList.copyOf(this.pages);
    }

    public Lock getLock() {
        return this.lock;
    }

    public Object getVisibilityMutex() {
        return this.visibilityMutex;
    }

    public @NonNull String getName() {
        return this.name;
    }

    public boolean isSaveToFile() {
        return this.saveToFile;
    }

    public @Nullable FileConfig getConfig() {
        return this.config;
    }

    public @NonNull Map<UUID, Integer> getViewerPages() {
        return this.viewerPages;
    }

    public @NonNull Set<UUID> getHidePlayers() {
        return this.hidePlayers;
    }

    public @NonNull Set<UUID> getShowPlayers() {
        return this.showPlayers;
    }

    public boolean isDefaultVisibleState() {
        return this.defaultVisibleState;
    }

    public boolean isDownOrigin() {
        return this.downOrigin;
    }

    public boolean isAlwaysFacePlayer() {
        return this.alwaysFacePlayer;
    }

    public @NonNull AtomicInteger getTickCounter() {
        return this.tickCounter;
    }

    public void setSaveToFile(boolean saveToFile) {
        this.saveToFile = saveToFile;
    }

    public void setAlwaysFacePlayer(boolean alwaysFacePlayer) {
        this.alwaysFacePlayer = alwaysFacePlayer;
    }
}
