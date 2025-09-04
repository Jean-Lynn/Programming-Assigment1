
package za.ac.seriesapp;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Series app = new Series();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            String opt = sc.nextLine().trim();

            switch (opt) {
                case "1":
                    app.CaptureSeriesInteractive(sc);
                    break;
                case "2":
                    System.out.print("Enter Series ID to search: ");
                    String sid = sc.nextLine().trim();
                    SeriesModel found = app.SearchSeries(sid);
                    if (found != null) System.out.println("Series found: " + found.toString());
                    else System.out.println("No series data could be found.");
                    break;
                case "3":
                    System.out.print("Enter Series ID to update: ");
                    String uid = sc.nextLine().trim();
                    System.out.print("Enter new name (leave blank to skip): ");
                    String nn = sc.nextLine();
                    System.out.print("Enter new age (leave blank to skip): ");
                    String na = sc.nextLine();
                    System.out.print("Enter new episodes (leave blank to skip): ");
                    String ne = sc.nextLine();
                    boolean updated = app.UpdateSeries(uid, nn, na, ne);
                    System.out.println(updated ? "Series updated." : "Update failed.");
                    break;
                case "4":
                    System.out.print("Enter Series ID to delete: ");
                    String did = sc.nextLine().trim();
                    boolean deleted = app.DeleteSeries(did, sc);
                    System.out.println(deleted ? "Series deleted." : "Delete cancelled or ID not found.");
                    break;
                case "5":
                    System.out.println(app.SeriesReport());
                    break;
                case "0":
                    app.ExitSeriesApplication();
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n=== TV Series Management ===");
        System.out.println("1. Capture new TV series");
        System.out.println("2. Search for a TV series by ID");
        System.out.println("3. Update a TV series by ID");
        System.out.println("4. Delete a TV series by ID");
        System.out.println("5. View series report");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }
}
    

