package cn.cyanbukkit.funnyArenaPixelList.category;

public class ViewCategory extends Category {
    private ViewCategory(String name, String displayName, int id, String placeholder) {
        super(name, displayName, id, "");
    }

    public static void loadCategories() {
        clear();
        ConfigurationSection categoriesConfig = FunnyArenaPixelList.instance.getConfig().getConfigurationSection("categories.view");
        if (categoriesConfig == null) {
            throw new IllegalStateException("找不到categories.view配置节点");
        }

        Set<String> categoryKeys = categoriesConfig.getKeys(false);
        for (String categoryName : categoryKeys) {
            ConfigurationSection categoryConfig = categoriesConfig.getConfigurationSection(categoryName);
            if (categoryConfig != null) {
                ViewCategory category = new ViewCategory(
                    categoryName,
                    categoryConfig.getString("display_name"),
                    categoryConfig.getInt("id"),
                    ""
                );
                register(categoryName, category);
            }
        }
    }

    public static ViewCategory valueOf(String name) {
        return (ViewCategory) getByName(name);
    }
}
