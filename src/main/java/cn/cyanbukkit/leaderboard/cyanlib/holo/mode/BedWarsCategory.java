package cn.cyanbukkit.leaderboard.cyanlib.holo.mode;

public enum BedWarsCategory {
    ALL("所有模式", 1, "bw1058_stats_kills", "bw1058_stats_wins", "bw1058_stats_bedsdestroyed"),
    SOLO("单挑模式", 2, "pgstats_kills_solo", "pgstats_wins_solo", "pgstats_bedbreaks_solo"),
    DOUBLE("双人模式", 3, "pgstats_kills_double", "pgstats_wins_double", "pgstats_bedbreaks_double"),
    TEAM_THREE("3v3v3v3", 4, "pgstats_kills_3v3v3v3", "pgstats_wins_3v3v3v3", "pgstats_bedbreaks_3v3v3v3"),
    TEAM("4v4v4v4", 5, "pgstats_kills_4v4v4v4", "pgstats_wins_4v4v4v4", "pgstats_bedbreaks_4v4v4v4");

    private final String DisplayName;

    private final int id;

    private final String PlaceHolderKill;

    private final String PlaceHolderWin;
    
    private final String PlaceHolderBedDestroy;

    BedWarsCategory(String DisplayName, int id, String PlaceHolderKill, String PlaceHolderWin, String PlaceHolderBedDestroy) {
        this.DisplayName = DisplayName;
        this.id = id;
        this.PlaceHolderKill = PlaceHolderKill;
        this.PlaceHolderWin = PlaceHolderWin;
        this.PlaceHolderBedDestroy = PlaceHolderBedDestroy;
    }

    public String getDisplayName() {
        return this.DisplayName;
    }

    public int getID() {
        return this.id;
    }

    public String getPlaceHolderKill() {
        return this.PlaceHolderKill;
    }

    public String getPlaceHolderWin() {
        return this.PlaceHolderWin;
    }
    
    public String getPlaceHolderBedDestroy() {
        return this.PlaceHolderBedDestroy;
    }

    public static BedWarsCategory getById(int id) {
        for (BedWarsCategory category : values()) {
            if (category.getID() == id)
                return category;
        }
        return null;
    }

    public static int getMinId() {
        int minId = Integer.MAX_VALUE;
        for (BedWarsCategory category : values()) {
            if (category.getID() < minId)
                minId = category.getID();
        }
        return minId;
    }

    public static int getMaxId() {
        int maxId = Integer.MIN_VALUE;
        for (BedWarsCategory category : values()) {
            if (category.getID() > maxId)
                maxId = category.getID();
        }
        return maxId;
    }
}
