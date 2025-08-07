package cn.cyanbukkit.leaderboard.type.data

/**
 * MySQl存什么这里就要加载到
 */
data class PlayerSQLData(
    /**
     * 子服-全息类型
     */
    val hologramInfo: String,
    var hologramCategory :  String,
    var time : String,
    var view : String,
    var arg : String,
    var players : String

)
