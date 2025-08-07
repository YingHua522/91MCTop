vpackage me.rin.leaderboard.database;

import me.rin.leaderboard.LeaderBoard;
import me.rin.leaderboard.utils.database.DataBase;
import me.rin.leaderboard.utils.database.KeyValue;
import org.bukkit.entity.Player;

import java.util.UUID;

public class SQLTool {

    private static final DataBase database = LeaderBoard.getDataBase();

    public static boolean isValueExists(UUID uuid) {
        return database.isValueExists(SQLInfo.TABLE_LEADERBOARD, new KeyValue("uuid", "uuid"), new KeyValue("uuid", uuid.toString()));
    }

    public static String get(UUID uuid, String key) {
        return database.dbSelectFirst(SQLInfo.TABLE_LEADERBOARD, key, new KeyValue("uuid", uuid.toString()));
    }

    public static void update(UUID uuid, String key, String value) {
        database.dbUpdate(SQLInfo.TABLE_LEADERBOARD, new KeyValue(key, value), new KeyValue("uuid", uuid.toString()));
    }

    public static void initialization(Player player) {
        if (!isValueExists(player.getUniqueId())) {
            database.dbInsert(SQLInfo.TABLE_LEADERBOARD, new KeyValue
                    ("uuid", player.getUniqueId().toString())
                    .add("name", player.getName())
                    .add("mode", "ALL")
                    .add("time", "LIFETIME")
                    .add("view", "TOP")
                    .add("players", "ALL")
                    .add("alignment", "CENTER"));
        }
    }
}
