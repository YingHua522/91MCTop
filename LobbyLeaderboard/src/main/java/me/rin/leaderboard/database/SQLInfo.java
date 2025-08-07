package me.rin.leaderboard.database;

import me.rin.leaderboard.utils.database.KeyValue;

public class SQLInfo {
    public static final String TABLE_LEADERBOARD = "game_leaderboard";

    public static final KeyValue KV_LEADERBOARD = new KeyValue
            ("uuid", "VARCHAR(36) PRIMARY KEY")
            .add("name", "VARCHAR(20)")
            .add("mode", "VARCHAR(32)")
            .add("time", "VARCHAR(32)")
            .add("view", "VARCHAR(32)")
            .add("players", "VARCHAR(32)")
            .add("alignment", "VARCHAR(32)");
}

