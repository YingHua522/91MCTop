package cn.cyanbukkit.leaderboard.type

enum class AlignmentCategory(
    val displayName: String,
    val id: Int
) {
    CENTER("中心对齐", 1),
    BLOCK("侧边对齐", 2);

    companion object {
        fun getById(id: Int): AlignmentCategory? {
            return AlignmentCategory.entries.firstOrNull { it.id == id }
        }

        fun getMinId(): Int {
            return AlignmentCategory.entries.toTypedArray().minOf { it.id }
        }

        fun getMaxId(): Int {
            return AlignmentCategory.entries.toTypedArray().maxOf { it.id }
        }
    }
}
