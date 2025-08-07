package cn.cyanbukkit.funnyArenaPixelList.category;

public class TimeCategory extends Category {
    private TimeCategory(String name, String displayName, int id, String placeholder) {
        super(name, displayName, id, placeholder);
    }

    public static void loadCategories() {
        clear();
        ConfigurationSection categoriesConfig = FunnyArenaPixelList.instance.getConfig().getConfigurationSection("categories.time");
        if (categoriesConfig == null) {
            throw new IllegalStateException("找不到categories.time配置节点");
        }

        Set<String> categoryKeys = categoriesConfig.getKeys(false);
        for (String categoryName : categoryKeys) {
            ConfigurationSection categoryConfig = categoriesConfig.getConfigurationSection(categoryName);
            if (categoryConfig != null) {
                TimeCategory category = new TimeCategory(
                    categoryName,
                    categoryConfig.getString("display_name"),
                    categoryConfig.getInt("id"),
                    categoryConfig.getString("placeholder")
                );
                register(categoryName, category);
            }
        }
    }

    public static TimeCategory valueOf(String name) {
        return (TimeCategory) getByName(name);
    }

    public String getPlaceHolder() {
        return getPlaceholder();
    }
    for (TimeCategory category : values()) {
      if (category.getID() > maxId)
        maxId = category.getID(); 
    } 
    return maxId;
  }
}
