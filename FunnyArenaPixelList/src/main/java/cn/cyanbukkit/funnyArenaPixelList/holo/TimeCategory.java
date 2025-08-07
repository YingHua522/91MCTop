package cn.cyanbukkit.funnyArenaPixelList.holo;

import lombok.Getter;

@Getter
public enum TimeCategory {

    ALLTIME("所有时间", "alltime"),
    HOURLY("每小时", "hourly"),
    DAILY("每天", "daily"),
    WEEKLY("每周", "weekly"),
    MONTHLY("每月", "monthly"),
    YEARLY("每年", "yearly");

    private final String chineseName;
    private final String englishName;

    TimeCategory(String chineseName, String englishName) {
        this.chineseName = chineseName;
        this.englishName = englishName;
    }

    // 根据给的值 找到对应的 类别 可能大写的小写的也有可能是中文也有可能是英文 根据这些文字匹配
    public static TimeCategory getByName(String name) {
        for (TimeCategory value : values()) {
            if (value.name().equalsIgnoreCase(name)
                    || value.chineseName.equalsIgnoreCase(name)
                    || value.englishName.equalsIgnoreCase(name)) {
                return value;
            }
        }
        return null;
    }

}