package utility;

import java.util.HashMap;

public class Box {

    public static void boxen(String title, HashMap<String, Integer> stats) {
        int padEndValue = title.length();

        for (String key : stats.keySet()) {
            String line = key + ": " + stats.get(key);
            if (line.length() > padEndValue) {
                padEndValue = line.length();
            }
        }
        System.out.println(padEndValue);
        int padLength = padEndValue + 8;
        System.out.println("+" + "=".repeat(padLength) + "+");

        // 2: represents the number of spaces after each pipe, one on each side so 2 in total.
        System.out.printf("| %-" + (padLength - 2) + "s |\n", title);
        System.out.println("+" + "=".repeat(padLength) + "+");
        for (String key : stats.keySet()) {
            // 4: represents the number of spaces after each pipe, one on each side so 2 in total.
            // and the ":" and another space next to it so all adds up to 4
            System.out.printf("| %s: %-" + (padLength - key.length() - 4) + "d |\n", key, stats.get(key));
        }
        System.out.println("+" + "-".repeat(padLength) + "+");
    }
}