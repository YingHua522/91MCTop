package cn.cyanbukkit.leaderboard.type

/**
 * 展示格式枚举
 * 使用Kotlin语法实现，完全替代Java版本
 */
enum class ViewCategory(
    val displayName: String,  // 显示名称
    val id: Int               // 分类ID
) {
    TOP("前十名", 1),
    AROUND("与你水平相似的玩家", 2);

    companion object {
        /**
         * 根据ID获取分类
         * @param id 分类ID
         * @return 对应的ViewCategory枚举，找不到返回null
         */
        fun getById(id: Int): ViewCategory? = entries.find { it.id == id }

        /**
         * 获取最小ID
         * @return 所有分类中的最小ID值
         */
        fun getMinId(): Int = entries.toTypedArray().minOf { it.id }

        /**
         * 获取最大ID
         * @return 所有分类中的最大ID值
         */
        fun getMaxId(): Int = entries.toTypedArray().maxOf { it.id }
    }
}