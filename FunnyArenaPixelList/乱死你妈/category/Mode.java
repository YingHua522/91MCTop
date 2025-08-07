package cn.cyanbukkit.funnyArenaPixelList.category;

import cn.cyanbukkit.funnyArenaPixelList.FunnyArenaPixelList;
import lombok.Getter;
import org.bukkit.configuration.ConfigurationSection;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Mode {
    private static final Map<String, Mode> modes = new HashMap<>();
    private static final Map<Integer, Mode> modesById = new HashMap<>();

    @Getter
    private final String name;

    @Getter
    private final String displayName;

    @Getter
    private final int id;

    @Getter
    private final String placeHolderKill;

    @Getter
    private final String placeHolderWin;

    private Mode(String name, String displayName, int id, String placeHolderKill, String placeHolderWin) {
        this.name = name;
        this.displayName = displayName;
        this.id = id;
        this.placeHolderKill = placeHolderKill;
        this.placeHolderWin = placeHolderWin;
    }

    public static void loadModes() {
        modes.clear();
        modesById.clear();
        ConfigurationSection modesConfig = FunnyArenaPixelList.instance.getConfig().getConfigurationSection("modes");
        if (modesConfig == null) {
            throw new IllegalStateException("找不到modes配置节点");
        }

        Set<String> modeKeys = modesConfig.getKeys(false);
        for (String modeName : modeKeys) {
            ConfigurationSection modeConfig = modesConfig.getConfigurationSection(modeName);
            if (modeConfig != null) {
                Mode mode = new Mode(
                    modeName,
                    modeConfig.getString("display_name"),
                    modeConfig.getInt("id"),
                    modeConfig.getString("placeholder_kill"),
                    modeConfig.getString("placeholder_win")
                );
                modes.put(modeName, mode);
                modesById.put(mode.getId(), mode);
            }
        }
    }

    public static Mode getByName(String name) {
        return modes.get(name);
    }

    public static Mode getById(int id) {
        return modesById.get(id);
    }

    public static int getMinId() {
        return modesById.keySet().stream().mapToInt(Integer::intValue).min().orElse(0);
    }

    public static int getMaxId() {
        return modesById.keySet().stream().mapToInt(Integer::intValue).max().orElse(0);
    }

    public static Mode[] values() {
        return modes.values().toArray(new Mode[0]);
    }
}