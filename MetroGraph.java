import java.util.*;

public class MetroGraph {

    private LinkedHashMap<String, ArrayList<String>> graph;

    public MetroGraph() {
        graph = new LinkedHashMap<>();
    }

    public void addStation(String station) {

        station = station.toLowerCase();

        if (!graph.containsKey(station)) {
            graph.put(station, new ArrayList<>());
        }

    }

    public void addConnection(String station1, String station2) {

        station1 = station1.toLowerCase();
        station2 = station2.toLowerCase();

        if (graph.containsKey(station1) && graph.containsKey(station2)) {

            graph.get(station1).add(station2);
            graph.get(station2).add(station1);

        }

    }

    public void displayMap() {

        System.out.println("\n=========================================");
        System.out.println("         DELHI METRO NETWORK");
        System.out.println("=========================================");

        for (String station : graph.keySet()) {

            System.out.println("\nStation : " + station);
            System.out.println("Connected Stations :");

            for (String neighbour : graph.get(station)) {
                System.out.println("   -> " + neighbour);
            }
        }
    }

    public void displayAllStations() {

        ArrayList<String> stations = new ArrayList<>(graph.keySet());

        Collections.sort(stations);

        System.out.println("\n=========================================");
        System.out.println("          ALL METRO STATIONS");
        System.out.println("=========================================");

        for (int i = 0; i < stations.size(); i++) {

            System.out.println((i + 1) + ". " + stations.get(i));

        }

    }

    public void searchStation(String station) {

        station = station.toLowerCase();

        if (!graph.containsKey(station)) {

            System.out.println("\nStation Not Found!");

            return;

        }

        System.out.println("\n=========================================");
        System.out.println("Station : " + station);
        System.out.println("=========================================");

        System.out.println("Connected Stations :");

        for (String neighbour : graph.get(station)) {

            System.out.println("-> " + neighbour);

        }

    }

    public void aboutProject() {

        System.out.println("\n=========================================");
        System.out.println("         PROJECT INFORMATION");
        System.out.println("=========================================");
        System.out.println("Project Name : Delhi Metro Route Finder");
        System.out.println("Language     : Java");
        System.out.println("Algorithm    : Breadth First Search (BFS)");
        System.out.println("Data Structures Used :");
        System.out.println(" - LinkedHashMap");
        System.out.println(" - ArrayList");
        System.out.println(" - Queue");
        System.out.println(" - HashSet");
        System.out.println("=========================================");

    }

    public void findShortestRoute(String source, String destination) {

        source = source.toLowerCase();
        destination = destination.toLowerCase();

        if (!graph.containsKey(source) || !graph.containsKey(destination)) {

            System.out.println("\nInvalid Station!");

            return;

        }

        Queue<String> queue = new LinkedList<>();
        HashSet<String> visited = new HashSet<>();
        HashMap<String, String> parent = new HashMap<>();

        queue.add(source);
        visited.add(source);

        while (!queue.isEmpty()) {

            String current = queue.poll();

            if (current.equals(destination)) {
                break;
            }

            for (String neighbour : graph.get(current)) {

                if (!visited.contains(neighbour)) {

                    visited.add(neighbour);
                    queue.add(neighbour);
                    parent.put(neighbour, current);

                }

            }

        }

        if (!visited.contains(destination)) {

            System.out.println("\nNo Route Found!");

            return;

        }

        ArrayList<String> path = new ArrayList<>();

        String current = destination;

        while (current != null) {

            path.add(current);

            current = parent.get(current);

        }

        Collections.reverse(path);

        System.out.println("\n=========================================");
        System.out.println("          SHORTEST ROUTE");
        System.out.println("=========================================");

        for (int i = 0; i < path.size(); i++) {

            System.out.println((i + 1) + ". " + path.get(i));

            if (i != path.size() - 1) {
                System.out.println("   |");
                System.out.println("   V");
            }

        }

        int stations = path.size();
        int distance = (stations - 1) * 2;
        int time = (stations - 1) * 2;

        int fare;

        if (stations <= 5)
            fare = 20;
        else if (stations <= 10)
            fare = 30;
        else if (stations <= 15)
            fare = 40;
        else
            fare = 50;

        System.out.println("\n=========================================");
        System.out.println("           JOURNEY SUMMARY");
        System.out.println("=========================================");
        System.out.println("Source              : " + source);
        System.out.println("Destination         : " + destination);
        System.out.println("Stations Travelled  : " + stations);
        System.out.println("Estimated Distance  : " + distance + " KM");
        System.out.println("Estimated Time      : " + time + " Minutes");
        System.out.println("Estimated Fare      : Rs " + fare);
        System.out.println("=========================================");

    }

}