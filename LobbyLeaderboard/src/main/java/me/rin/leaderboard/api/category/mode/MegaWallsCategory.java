package me.rin.leaderboard.api.category.mode;

public enum MegaWallsCategory {
  ALL("所有职业", 1, "megawalls_finalkills", "megawalls_wins", "megawalls_masterpoints"),
  ARCANIST("奥术师", 2, getClassesFinalKills("arcanist"), getClassesWins("arcanist"), getClassesMasterPoints("arcanist")),
  ASSASSIN("刺客", 3, getClassesFinalKills("assassin"), getClassesWins("assassin"), getClassesMasterPoints("assassin")),
  AUTOMATON("机器人", 4, getClassesFinalKills("automaton"), getClassesWins("automaton"), getClassesMasterPoints("automaton")),
  BLAZE("烈焰人", 5, getClassesFinalKills("blaze"), getClassesWins("blaze"), getClassesMasterPoints("blaze")),
  COW("牛", 6, getClassesFinalKills("cow"), getClassesWins("cow"), getClassesMasterPoints("cow")),
  CREEPER("爬行者", 7, getClassesFinalKills("creeper"), getClassesWins("creeper"), getClassesMasterPoints("creeper")),
  DRAGON("龙", 8, getClassesFinalKills("dragon"), getClassesWins("dragon"), getClassesMasterPoints("dragon")),
  DREADLORD("恐惧魔王", 9, getClassesFinalKills("dreadlord"), getClassesWins("dreadlord"), getClassesMasterPoints("dreadlord")),
  ENDERMAN("末影人", 10, getClassesFinalKills("enderman"), getClassesWins("enderman"), getClassesMasterPoints("enderman")),
  GOLEM("铁傀儡", 11, getClassesFinalKills("golem"), getClassesWins("golem"), getClassesMasterPoints("golem")),
  HEROBRINE("HIM", 12, getClassesFinalKills("herobrine"), getClassesWins("herobrine"), getClassesMasterPoints("herobrine")),
  HUNTER("猎人", 13, getClassesFinalKills("hunter"), getClassesWins("hunter"), getClassesMasterPoints("hunter")),
  MOLEMAN("鼹鼠", 14, getClassesFinalKills("moleman"), getClassesWins("moleman"), getClassesMasterPoints("moleman")),
  PHOENIX("凤凰", 15, getClassesFinalKills("phoenix"), getClassesWins("phoenix"), getClassesMasterPoints("phoenix")),
  PIGMAN("猪人", 16, getClassesFinalKills("pigman"), getClassesWins("pigman"), getClassesMasterPoints("pigman")),
  PIRATE("海盗", 17, getClassesFinalKills("pirate"), getClassesWins("pirate"), getClassesMasterPoints("pirate")),
  RENEGADE("不法者", 18, getClassesFinalKills("renegade"), getClassesWins("renegade"), getClassesMasterPoints("renegade")),
  SHAMAN("萨满", 19, getClassesFinalKills("shaman"), getClassesWins("shaman"), getClassesMasterPoints("shaman")),
  SHARK("鲨鱼", 20, getClassesFinalKills("shark"), getClassesWins("shark"), getClassesMasterPoints("shark")),
  SKELETON("骷髅", 21, getClassesFinalKills("skeleton"), getClassesWins("skeleton"), getClassesMasterPoints("skeleton")),
  SNOWMAN("雪人", 22, getClassesFinalKills("snowman"), getClassesWins("snowman"), getClassesMasterPoints("snowman")),
  SPIDER("蜘蛛", 23, getClassesFinalKills("spider"), getClassesWins("spider"), getClassesMasterPoints("spider")),
  SQUID("鱿鱼", 24, getClassesFinalKills("squid"), getClassesWins("squid"), getClassesMasterPoints("squid")),
  WEREWOLF("狼人", 25, getClassesFinalKills("werewolf"), getClassesWins("werewolf"), getClassesMasterPoints("werewolf")),
  ZOMBIE("僵尸", 26, getClassesFinalKills("zombie"), getClassesWins("zombie"), getClassesMasterPoints("zombie"));


  private final String DisplayName;

  private final int id;

  private final String PlaceHolderKill;

  private final String PlaceHolderWin;

  private final String PlaceHolderMasterPoints;

  MegaWallsCategory(String DisplayName, int id, String PlaceHolderKill, String PlaceHolderWin, String PlaceHolderMasterPoints) {
    this.DisplayName = DisplayName;
    this.id = id;
    this.PlaceHolderKill = PlaceHolderKill;
    this.PlaceHolderWin = PlaceHolderWin;
    this.PlaceHolderMasterPoints = PlaceHolderMasterPoints;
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

  public String getPlaceHolderMasterPoints() {
    return this.PlaceHolderMasterPoints;
  }
  
  public static MegaWallsCategory getById(int id) {
    for (MegaWallsCategory category : values()) {
      if (category.getID() == id)
        return category; 
    } 
    return null;
  }
  
  public static int getMinId() {
    int minId = Integer.MAX_VALUE;
    for (MegaWallsCategory category : values()) {
      if (category.getID() < minId)
        minId = category.getID(); 
    } 
    return minId;
  }
  
  public static int getMaxId() {
    int maxId = Integer.MIN_VALUE;
    for (MegaWallsCategory category : values()) {
      if (category.getID() > maxId)
        maxId = category.getID(); 
    } 
    return maxId;
  }

  private static String getClassesFinalKills(String a) {
    return "megawalls_classes_" + a + "_finalkills";
  }

  private static String getClassesWins(String a) {
    return "megawalls_classes_" + a + "_wins";
  }

  private static String getClassesMasterPoints(String a) {
    return "megawalls_classes_" + a + "_masterpoints";
  }
}
