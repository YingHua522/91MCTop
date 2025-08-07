package me.rin.leaderboard.manager;

import lombok.Getter;
import me.rin.leaderboard.LeaderBoard;
import me.rin.leaderboard.gui.Menu;
import me.rin.leaderboard.manager.type.BedWarsLines;
import me.rin.leaderboard.manager.type.MegaWallsLines;
import me.rin.leaderboard.utils.chat.CC;
import me.rin.leaderboard.utils.holographic.Holographic;
import me.rin.leaderboard.utils.holographic.HolographicLine;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

import java.io.File;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Holograms {

    static JavaPlugin plugin = LeaderBoard.getInstance();

    static Location boardLoc = new Location(Bukkit.getWorld("world"), 0.5, 65.0, 0.5);

    static YamlConfiguration config = YamlConfiguration.loadConfiguration(new File(plugin.getDataFolder(), "config.yml"));

    static Location firstLoc = new Location(
            Bukkit.getWorld(config.getString("Holograms.world")),
            config.getDouble("Holograms.location.kill.x"),
            config.getDouble("Holograms.location.kill.y"),
            config.getDouble("Holograms.location.kill.z")
    );

    static Location secondLoc = new Location(
            Bukkit.getWorld(config.getString("Holograms.world")),
            config.getDouble("Holograms.location.win.x"),
            config.getDouble("Holograms.location.win.y"),
            config.getDouble("Holograms.location.win.z")
    );

    static Location thirdLoc = new Location(
            Bukkit.getWorld(config.getString("Holograms.world")),
            config.getDouble("Holograms.location.level.x"),
            config.getDouble("Holograms.location.level.y"),
            config.getDouble("Holograms.location.level.z")
    );

    static Location toggleLoc = new Location(
            Bukkit.getWorld(config.getString("Holograms.world")),
            config.getDouble("Holograms.location.toggle.x"),
            config.getDouble("Holograms.location.toggle.y"),
            config.getDouble("Holograms.location.toggle.z")
    );

    static List<String> gg = CC.translate(Arrays.asList("&cgg","&6gg","&egg","&agg","&bgg","&9gg","&5gg","&cgg","&6gg","&egg","&agg","&bgg","&9gg","&5gg"));

    Player player;
    Holographic level;
    Holographic winsel;
    Holographic fksel;
    Holographic selector;

    static HashMap<UUID,String> utn = new HashMap<>();

    public Holograms(Player p){
        this.player = p;
    }

    public void init(){
        level = new Holographic(firstLoc);
        winsel = new Holographic(secondLoc);
        fksel = new Holographic(thirdLoc);
        selector = new Holographic(toggleLoc);
        initClickableLine();
        for (Holographic hologram : Arrays.asList(level,winsel,fksel,selector)) {
            hologram.display(player);
        }
    }

    public void remove(){
        for (Holographic hologram : Arrays.asList(level,winsel,fksel, selector)) {
            hologram.remove();
        }
    }

    public void initClickableLine(){
        UUID uuid = player.getUniqueId();
        String category = LeaderBoard.getInstance().getConfig().getString("type");

        if (category.equalsIgnoreCase("BedWars")) {
            winsel.setLines(BedWarsLines.getSecondLines(player));
            fksel.setLines(BedWarsLines.getFirstLines(player));
            level.setLines(BedWarsLines.getThirdLines(player));
            selector.setLines(BedWarsLines.getSelectorLines(player));
        } else if (category.equalsIgnoreCase("MegaWalls")) {
            winsel.setLines(MegaWallsLines.getSecondLines(player));
            fksel.setLines(MegaWallsLines.getFirstLines(player));
            level.setLines(MegaWallsLines.getThirdLines(player));
            selector.setLines(MegaWallsLines.getSelectorLines(player));
        } else {
            winsel.setLines(gg);
            fksel.setLines(gg);
            level.setLines(gg);
            selector.setLines(gg);
        }

        new BukkitRunnable(){
            @Override
            public void run() {
                update();
            }
        }.runTaskLaterAsynchronously(LeaderBoard.getInstance(),2L);
    }

    public void update(){
        new BukkitRunnable() {
            @Override
            public void run() {
                //Update Code Here
                String category = LeaderBoard.getInstance().getConfig().getString("type");

                List<String> selectorList;
                List<String> firstList;
                List<String> secondList;
                List<String> thirdList;

                if (category.equalsIgnoreCase("BedWars")) {
                    selectorList = BedWarsLines.getSelectorLines(player);
                    firstList = BedWarsLines.getFirstLines(player);
                    secondList = BedWarsLines.getSecondLines(player);
                    thirdList = BedWarsLines.getThirdLines(player);
                } else if (category.equalsIgnoreCase("MegaWalls")) {
                    selectorList = MegaWallsLines.getSelectorLines(player);
                    firstList = MegaWallsLines.getFirstLines(player);
                    secondList = MegaWallsLines.getSecondLines(player);
                    thirdList = MegaWallsLines.getThirdLines(player);
                } else {
                    selectorList = gg;
                    firstList = gg;
                    secondList = gg;
                    thirdList = gg;
                }


                //Selector Hologram Update
                setText(selector,1, selectorList.get(1));
                setText(selector,2, selectorList.get(2));
                setText(selector,3, selectorList.get(3));
                setText(selector,4, selectorList.get(4));

                //Hologram Update
                for (int i = 0; i < 15; i++) {
                    setText(level, i, i < firstList.size() ? firstList.get(i) : " ");
                    setText(fksel, i, i < secondList.size() ? secondList.get(i) : " ");
                    setText(winsel, i, i < thirdList.size() ? thirdList.get(i) : " ");
                }
            }
        }.runTaskAsynchronously(LeaderBoard.getInstance());
    }

    public String getId(String str){
        return str+player.getName();
    }


    public void onClick(Integer entityId) {
        List<HolographicLine> allLines = Stream.of(
                selector.getLines(),
                level.getLines(),
                fksel.getLines(),
                winsel.getLines()
        ).flatMap(Collection::stream).collect(Collectors.toList());

        for (HolographicLine line : allLines) {
            if (entityId.equals(line.getEntityId(player))) {
                new Menu().openMenu(player);
            }
        }
    }

    public void setText(Holographic hg,Integer line,String str){
        hg.setLine(line,str);
    }

}
