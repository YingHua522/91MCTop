package cn.cyanbukkit.funnyArenaPixelList.category;

public class AlignmentCategory extends Category {
    private AlignmentCategory(String name, String displayName, int id, String placeholder) {
        super(name, displayName, id, "");
    }

    public static void loadCategories() {
        clear();
        ConfigurationSection categoriesConfig = FunnyArenaPixelList.instance.getConfig().getConfigurationSection("categories.alignment");
        if (categoriesConfig == null) {
            throw new IllegalStateException("找不到categories.alignment配置节点");
        }

        Set<String> categoryKeys = categoriesConfig.getKeys(false);
        for (String categoryName : categoryKeys) {
            ConfigurationSection categoryConfig = categoriesConfig.getConfigurationSection(categoryName);
            if (categoryConfig != null) {
                AlignmentCategory category = new AlignmentCategory(
                    categoryName,
                    categoryConfig.getString("display_name"),
                    categoryConfig.getInt("id"),
                    ""
                );
                register(categoryName, category);
            }
        }
    }

    public static AlignmentCategory valueOf(String name) {
        return (AlignmentCategory) getByName(name);
    }
}
