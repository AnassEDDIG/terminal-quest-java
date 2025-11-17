package game;

import player.Player;
import player.PlayerFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Scanner;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class IntroManager {

    private static final int LINE_DELAY_SECONDS = 2;

    public static Player handleIntro() {
        Scanner scanner = new Scanner(System.in);

        // Read intro scripts
        String partOnePath = "/story/intro_part_1.txt";
        String partTwoPath = "/story/intro_part_2.txt";

        String name;
        int type;

        try (ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1)) {

            // Display part one
            displayScript(partOnePath, scheduler, LINE_DELAY_SECONDS);

            // Get player name
            name = scanner.nextLine();

            // Display part two, replacing {playerName} dynamically
            displayScript(partTwoPath, scheduler, LINE_DELAY_SECONDS, name);

            // Wait for all scheduled lines to finish
            scheduler.shutdown();
            scheduler.awaitTermination(30, TimeUnit.SECONDS);

            // Get player type
            type = scanner.nextInt();
            return PlayerFactory.create(type, name);

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Error during intro sequence", e);
        }
    }

    // Method to display a script file with optional name replacement
    private static void displayScript(String path, ScheduledExecutorService scheduler, int delaySeconds, String... replacements) throws IOException {
        InputStream stream = IntroManager.class.getResourceAsStream(path);
        if (stream == null) throw new RuntimeException("File not found: " + path);

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream))) {
            String line;
            int timer = 0;
            while ((line = reader.readLine()) != null) {
                if (replacements.length > 0) {
                    line = line.replace("{playerName}", replacements[0]);
                }
                String finalLine = line;
                scheduler.schedule(() -> System.out.println(finalLine), timer, TimeUnit.SECONDS);
                timer += delaySeconds;
            }
        }
    }

}
