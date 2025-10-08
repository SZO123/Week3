package Workbook_3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class VideoGameApp {
    public static void main(String[] args) {
        String filePath = "videogames.csv";
        List<VideoGame> games = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length != 5) {
                    System.out.println("Skipping invalid line: " + line);
                    continue;
                }

                String title = parts[0].trim();
                String platform = parts[1].trim();
                String genre = parts[2].trim();
                int year = Integer.parseInt(parts[3].trim());
                double rating = Double.parseDouble(parts[4].trim());

                games.add(new VideoGame(title, platform, year, genre, rating));
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        if (games.isEmpty()) {
            System.out.println("No games loaded.");
            return;
        }

        int totalGames = games.size();
        double totalRating = 0;
        int oldestYear = Integer.MAX_VALUE;
        int pcCount = 0;

        for (VideoGame game : games) {
            totalRating += game.getRating();
            if (game.getYear() < oldestYear) {
                oldestYear = game.getYear();
            }
            if (game.getPlatform().equalsIgnoreCase("PC")) {
                pcCount++;
            }
        }

        double avgRating = totalRating / totalGames;

        System.out.println(" Video Game Stats ");
        System.out.println("---------------------------");
        System.out.println("Total games loaded: " + totalGames);
        System.out.printf("Average rating: %.2f%n", avgRating);
        System.out.println("Oldest release year: " + oldestYear);
        System.out.println("Number of PC titles: " + pcCount);
    }
}