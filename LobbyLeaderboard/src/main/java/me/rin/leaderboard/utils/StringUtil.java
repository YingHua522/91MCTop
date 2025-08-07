package me.rin.leaderboard.utils;

import me.rin.leaderboard.LeaderBoard;

public class StringUtil {

    public static String padStringToLength(String inputString) {
        int currentLength = calculateLength(inputString);
        int targetLength = LeaderBoard.getInstance().getConfig().getInt("Holograms.targetLength");
        int intervalCount = targetLength - currentLength;
        if (intervalCount <= 0) {
            return inputString;
        } else {
            String padding = " ".repeat(intervalCount);
            String outputString = inputString.replace("%interval%", padding);
            return outputString;
        }
    }

    public static int calculateLength(String inputString) {
        boolean skipNextChar = false;
        int length = 0;
        for (int i = 0; i < inputString.length(); i++) {
            char c = inputString.charAt(i);
            if (skipNextChar) {
                skipNextChar = false;
            } else if (c == '§') {
                skipNextChar = true;
            } else {
                length++;
            }
        }
        return length;
    }

}
