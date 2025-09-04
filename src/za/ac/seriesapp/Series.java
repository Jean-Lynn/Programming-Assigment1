
package za.ac.seriesapp;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Series {
    
    private List<SeriesModel> collection;

    public Series() {
        collection = new ArrayList<>();
    }

    // Capture interactively
    public boolean CaptureSeriesInteractive(Scanner sc) {
        System.out.print("Enter Series ID: ");
        String id = sc.nextLine().trim();
        if (id.isEmpty() || findById(id) != null) {
            System.out.println("Invalid or duplicate ID.");
            return false;
        }

        System.out.print("Enter Series Name: ");
        String name = sc.nextLine().trim();

        String age = "";
        while (true) {
            System.out.print("Enter Age Restriction (2-18): ");
            String input = sc.nextLine().trim();
            if (!isNumeric(input)) {
                System.out.println("Only numbers allowed.");
                continue;
            }
            int ai = Integer.parseInt(input);
            if (ai < 2 || ai > 18) {
                System.out.println("Age must be between 2 and 18.");
                continue;
            }
            age = String.valueOf(ai);
            break;
        }

        String episodes = "";
        while (true) {
            System.out.print("Enter Number of Episodes: ");
            String ep = sc.nextLine().trim();
            if (!isNumeric(ep)) {
                System.out.println("Only numbers allowed.");
                continue;
            }
            episodes = ep;
            break;
        }

        SeriesModel m = new SeriesModel(id, name, age, episodes);
        collection.add(m);
        System.out.println("Series details successfully saved.");
        return true;
    }

    // Capture non-interactive (used in tests)
    public boolean CaptureSeries(String id, String name, String ageStr, String episodes) {
        if (id == null || id.trim().isEmpty()) return false;
        if (findById(id) != null) return false;
        if (!isNumeric(ageStr)) return false;
        int age = Integer.parseInt(ageStr);
        if (age < 2 || age > 18) return false;
        if (!isNumeric(episodes)) return false;
        SeriesModel m = new SeriesModel(id, name, String.valueOf(age), episodes);
        collection.add(m);
        return true;
    }

    public SeriesModel SearchSeries(String id) {
        return findById(id);
    }

    public boolean UpdateSeries(String id, String newName, String newAgeStr, String newEpisodes) {
        SeriesModel m = findById(id);
        if (m == null) return false;

        if (newName != null && !newName.trim().isEmpty()) m.SeriesName = newName;
        if (newAgeStr != null && !newAgeStr.trim().isEmpty()) {
            if (!isNumeric(newAgeStr)) return false;
            int a = Integer.parseInt(newAgeStr);
            if (a < 2 || a > 18) return false;
            m.SeriesAge = String.valueOf(a);
        }
        if (newEpisodes != null && !newEpisodes.trim().isEmpty()) {
            if (!isNumeric(newEpisodes)) return false;
            m.SeriesNumberOfEpisodes = newEpisodes;
        }
        return true;
    }

    public boolean DeleteSeries(String id, Scanner sc) {
        SeriesModel m = findById(id);
        if (m == null) return false;
        System.out.print("Are you sure you want to delete series " + id + " (Y/N)? ");
        String ans = sc.nextLine().trim();
        if (ans.equalsIgnoreCase("Y")) {
            collection.remove(m);
            return true;
        }
        return false;
    }

    // Non-interactive delete (for tests)
    public boolean DeleteSeriesById(String id) {
        SeriesModel m = findById(id);
        if (m == null) return false;
        collection.remove(m);
        return true;
    }

    public String SeriesReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Series Report ===\n");
        if (collection.isEmpty()) {
            sb.append("No series captured.\n");
            return sb.toString();
        }
        int totalEpisodes = 0;
        for (SeriesModel m : collection) {
            sb.append(m.toString()).append("\n");
            try { totalEpisodes += Integer.parseInt(m.SeriesNumberOfEpisodes); } catch (Exception e) {}
        }
        sb.append("---------------------\n");
        sb.append("Total Series: ").append(collection.size()).append("\n");
        sb.append("Total Episodes: ").append(totalEpisodes).append("\n");
        return sb.toString();
    }

    public void ExitSeriesApplication() {
        System.out.println("Exiting Series Application. Goodbye.");
    }

    // helpers
    private SeriesModel findById(String id) {
        for (SeriesModel m : collection) {
            if (id.equalsIgnoreCase(m.SeriesId)) return m;
        }
        return null;
    }

    private boolean isNumeric(String s) {
        if (s == null || s.isEmpty()) return false;
        for (char c : s.toCharArray()) if (!Character.isDigit(c)) return false;
        return true;
    }

    // visible for tests
    List<SeriesModel> getAll() { return collection; }
}
    

