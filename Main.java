import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        MetroGraph metro = new MetroGraph();
        MetroData.loadMetro(metro);

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n=================================================");
            System.out.println("          DELHI METRO ROUTE FINDER");
            System.out.println("=================================================");
            System.out.println("1. Display Metro Map");
            System.out.println("2. Display All Stations");
            System.out.println("3. Find Shortest Route");
            System.out.println("4. Search Station");
            System.out.println("5. About Project");
            System.out.println("6. Exit");
            System.out.println("=================================================");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    metro.displayMap();
                    break;

                case 2:
                    metro.displayAllStations();
                    break;

                case 3:

                    System.out.print("\nEnter Source Station : ");
                    String source = sc.nextLine();

                    System.out.print("Enter Destination Station : ");
                    String destination = sc.nextLine();

                    metro.findShortestRoute(source, destination);

                    break;

                case 4:

                    System.out.print("\nEnter Station Name : ");
                    String station = sc.nextLine();

                    metro.searchStation(station);

                    break;

                case 5:

                    metro.aboutProject();

                    break;

                case 6:

                    System.out.println("\nThank You!");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("\nInvalid Choice!");

            }

        }

    }

}