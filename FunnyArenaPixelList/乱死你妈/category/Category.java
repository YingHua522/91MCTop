package cn.cyanbukkit.funnyArenaPixelList.category;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Category {
    protected static final Map<String, Category> categories = new HashMap<>();
    protected static final Map<Integer, Category> categoriesById = new HashMap<>();

    @Getter
    private final String name;

    @Getter
    private final String displayName;

    @Getter
    private final int id;

    @Getter
    private final String placeholder;

    protected Category(String name, String displayName, int id, String placeholder) {
        this.name = name;
        this.displayName = displayName;
        this.id = id;
        this.placeholder = placeholder;
    }

    protected static void register(String name, Category category) {
        categories.put(name, category);
        categoriesById.put(category.getId(), category);
    }

    public static Category getByName(String name) {
        return categories.get(name);
    }

    public static Category getById(int id) {
        return categoriesById.get(id);
    }

    public static int getMinId() {
        return categoriesById.keySet().stream().mapToInt(Integer::intValue).min().orElse(0);
    }

    public static int getMaxId() {
        return categoriesById.keySet().stream().mapToInt(Integer::intValue).max().orElse(0);
    }

    public static Category[] values() {
        return categories.values().toArray(new Category[0]);
    }

    protected static void clear() {
        categories.clear();
        categoriesById.clear();
    }
}