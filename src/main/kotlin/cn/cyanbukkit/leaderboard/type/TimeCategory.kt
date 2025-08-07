package cn.cyanbukkit.leaderboard.type

import com.avaje.ebeaninternal.server.lib.sql.Prefix.e

/**
 * 事件时间分类枚举
 * 使用Kotlin语法实现，完全替代Java版本
 */
enum class TimeCategory(
    val displayName: String,  // 显示名称
    val id: Int,              // 分类ID
    val placeHolder: String   // 占位符
) {
    WEEKLY("每周", 1, "weekly"),
    MONTHLY("每月", 2, "monthly"),
    LIFETIME("生涯", 3, "alltime");

    companion object {
        /**
         * 根据ID获取分类
         * @param id 分类ID
         * @return 对应的TimeCategory枚举，找不到返回null
         */
        fun getById(id: Int): TimeCategory? = entries.find { it.id == id }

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

        fun getByValue(text: String) : TimeCategory? = entries.find { pr -> pr.name == text }

    }
}