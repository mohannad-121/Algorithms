import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Scanner;
import java.util.Set;

public class AlgorithmComparisonDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GraphScenario scenario = promptGraphSelection(scanner);
        List<String> nodes = new ArrayList<>(scenario.graph.keySet());
        Collections.sort(nodes);

        System.out.println();
        System.out.println("Available nodes: " + String.join(", ", nodes));

        String start = promptNode(scanner, "Enter start node: ", scenario.graph);
        String goal = promptNode(scanner, "Enter goal node: ", scenario.graph);

        while (goal.equals(start)) {
            System.out.println("Start and goal must be different.");
            goal = promptNode(scanner, "Enter goal node: ", scenario.graph);
        }

        SearchResult dijkstraResult = dijkstra(scenario.graph, start, goal);
        SearchResult aStarResult = aStar(scenario, start, goal);

        System.out.println();
        System.out.println("Graph: " + scenario.name);
        System.out.println("Heuristic note: " + scenario.heuristicNote);
        System.out.println();
        printResult("Dijkstra's Algorithm", dijkstraResult);
        System.out.println();
        printResult("A* Search Algorithm", aStarResult);
        System.out.println();
        printSummary(dijkstraResult, aStarResult);
    }

    private static GraphScenario promptGraphSelection(Scanner scanner) {
        List<GraphScenario> scenarios = buildScenarios();

        while (true) {
            System.out.println("Choose a demo graph:");
            for (int index = 0; index < scenarios.size(); index++) {
                System.out.println((index + 1) + ". " + scenarios.get(index).name);
            }
            System.out.print("Enter choice: ");
            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= scenarios.size()) {
                    return scenarios.get(choice - 1);
                }
            } catch (NumberFormatException ignored) {
            }

            System.out.println("Invalid choice. Please select 1 or 2.");
            System.out.println();
        }
    }

    private static String promptNode(Scanner scanner, String prompt, Map<String, Map<String, Integer>> graph) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toUpperCase();
            if (graph.containsKey(input)) {
                return input;
            }
            System.out.println("Unknown node. Please enter one of the listed nodes.");
        }
    }

    private static List<GraphScenario> buildScenarios() {
        List<GraphScenario> scenarios = new ArrayList<>();

        scenarios.add(new GraphScenario(
            "Campus Route Graph",
            "Euclidean distance is informative here, so A* tends to focus on the goal.",
            createCampusGraph(),
            createCampusPositions()
        ));

        scenarios.add(new GraphScenario(
            "Warehouse Route Graph",
            "The coordinates are less aligned with the cheapest weighted route, so A* behaves more like Dijkstra.",
            createWarehouseGraph(),
            createWarehousePositions()
        ));

        return scenarios;
    }

    private static Map<String, Map<String, Integer>> createCampusGraph() {
        Map<String, Map<String, Integer>> graph = new LinkedHashMap<>();
        addUndirectedEdge(graph, "A", "B", 4);
        addUndirectedEdge(graph, "A", "C", 2);
        addUndirectedEdge(graph, "B", "C", 1);
        addUndirectedEdge(graph, "B", "D", 5);
        addUndirectedEdge(graph, "C", "D", 8);
        addUndirectedEdge(graph, "C", "E", 10);
        addUndirectedEdge(graph, "D", "E", 2);
        addUndirectedEdge(graph, "D", "F", 6);
        addUndirectedEdge(graph, "E", "F", 2);
        addUndirectedEdge(graph, "E", "G", 3);
        addUndirectedEdge(graph, "F", "H", 2);
        addUndirectedEdge(graph, "G", "H", 2);
        return graph;
    }

    private static Map<String, Coordinate> createCampusPositions() {
        Map<String, Coordinate> positions = new HashMap<>();
        positions.put("A", new Coordinate(0, 4));
        positions.put("B", new Coordinate(2, 6));
        positions.put("C", new Coordinate(2, 3));
        positions.put("D", new Coordinate(5, 5));
        positions.put("E", new Coordinate(6, 2));
        positions.put("F", new Coordinate(8, 4));
        positions.put("G", new Coordinate(8, 1));
        positions.put("H", new Coordinate(10, 3));
        return positions;
    }

    private static Map<String, Map<String, Integer>> createWarehouseGraph() {
        Map<String, Map<String, Integer>> graph = new LinkedHashMap<>();
        addUndirectedEdge(graph, "S", "A", 2);
        addUndirectedEdge(graph, "S", "B", 2);
        addUndirectedEdge(graph, "A", "C", 2);
        addUndirectedEdge(graph, "B", "D", 2);
        addUndirectedEdge(graph, "C", "E", 2);
        addUndirectedEdge(graph, "D", "E", 2);
        addUndirectedEdge(graph, "E", "F", 2);
        addUndirectedEdge(graph, "F", "G", 2);
        addUndirectedEdge(graph, "C", "T", 9);
        addUndirectedEdge(graph, "D", "T", 8);
        addUndirectedEdge(graph, "G", "T", 2);
        addUndirectedEdge(graph, "B", "C", 2);
        addUndirectedEdge(graph, "A", "D", 3);
        return graph;
    }

    private static Map<String, Coordinate> createWarehousePositions() {
        Map<String, Coordinate> positions = new HashMap<>();
        positions.put("S", new Coordinate(0, 2));
        positions.put("A", new Coordinate(2, 4));
        positions.put("B", new Coordinate(2, 1));
        positions.put("C", new Coordinate(4, 4));
        positions.put("D", new Coordinate(4, 1));
        positions.put("E", new Coordinate(6, 2));
        positions.put("F", new Coordinate(8, 2));
        positions.put("G", new Coordinate(10, 2));
        positions.put("T", new Coordinate(5, 5));
        return positions;
    }

    private static void addUndirectedEdge(Map<String, Map<String, Integer>> graph, String from, String to, int weight) {
        graph.computeIfAbsent(from, key -> new LinkedHashMap<>()).put(to, weight);
        graph.computeIfAbsent(to, key -> new LinkedHashMap<>()).put(from, weight);
    }

    private static SearchResult dijkstra(Map<String, Map<String, Integer>> graph, String start, String goal) {
        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> previous = new HashMap<>();
        Set<String> visited = new HashSet<>();
        List<String> expandedOrder = new ArrayList<>();

        for (String node : graph.keySet()) {
            distances.put(node, Integer.MAX_VALUE);
            previous.put(node, null);
        }

        distances.put(start, 0);

        PriorityQueue<NodeScore> queue = new PriorityQueue<>(Comparator.comparingDouble(score -> score.priority));
        queue.offer(new NodeScore(start, 0, 0));

        while (!queue.isEmpty()) {
            NodeScore current = queue.poll();
            if (visited.contains(current.node)) {
                continue;
            }

            visited.add(current.node);
            expandedOrder.add(current.node);

            if (current.node.equals(goal)) {
                break;
            }

            for (Map.Entry<String, Integer> edge : graph.get(current.node).entrySet()) {
                String neighbor = edge.getKey();
                int weight = edge.getValue();
                if (distances.get(current.node) == Integer.MAX_VALUE) {
                    continue;
                }

                int candidateDistance = distances.get(current.node) + weight;
                if (candidateDistance < distances.get(neighbor)) {
                    distances.put(neighbor, candidateDistance);
                    previous.put(neighbor, current.node);
                    queue.offer(new NodeScore(neighbor, candidateDistance, candidateDistance));
                }
            }
        }

        return new SearchResult(reconstructPath(previous, start, goal), distances.get(goal), expandedOrder);
    }

    private static SearchResult aStar(GraphScenario scenario, String start, String goal) {
        Map<String, Integer> gScore = new HashMap<>();
        Map<String, String> previous = new HashMap<>();
        Set<String> visited = new HashSet<>();
        List<String> expandedOrder = new ArrayList<>();

        for (String node : scenario.graph.keySet()) {
            gScore.put(node, Integer.MAX_VALUE);
            previous.put(node, null);
        }

        gScore.put(start, 0);

        PriorityQueue<NodeScore> open = new PriorityQueue<>(Comparator.comparingDouble(score -> score.priority));
        open.offer(new NodeScore(start, 0, heuristic(scenario, start, goal)));

        while (!open.isEmpty()) {
            NodeScore current = open.poll();
            if (visited.contains(current.node)) {
                continue;
            }

            visited.add(current.node);
            expandedOrder.add(current.node);

            if (current.node.equals(goal)) {
                break;
            }

            for (Map.Entry<String, Integer> edge : scenario.graph.get(current.node).entrySet()) {
                String neighbor = edge.getKey();
                int weight = edge.getValue();
                if (gScore.get(current.node) == Integer.MAX_VALUE) {
                    continue;
                }

                int tentativeScore = gScore.get(current.node) + weight;
                if (tentativeScore < gScore.get(neighbor)) {
                    gScore.put(neighbor, tentativeScore);
                    previous.put(neighbor, current.node);
                    double fScore = tentativeScore + heuristic(scenario, neighbor, goal);
                    open.offer(new NodeScore(neighbor, tentativeScore, fScore));
                }
            }
        }

        return new SearchResult(reconstructPath(previous, start, goal), gScore.get(goal), expandedOrder);
    }

    private static double heuristic(GraphScenario scenario, String node, String goal) {
        Coordinate from = scenario.positions.get(node);
        Coordinate to = scenario.positions.get(goal);
        double dx = to.x - from.x;
        double dy = to.y - from.y;
        return Math.sqrt((dx * dx) + (dy * dy));
    }

    private static List<String> reconstructPath(Map<String, String> previous, String start, String goal) {
        List<String> path = new ArrayList<>();
        String current = goal;

        while (current != null) {
            path.add(current);
            current = previous.get(current);
        }

        Collections.reverse(path);
        if (path.isEmpty() || !path.get(0).equals(start)) {
            return Collections.emptyList();
        }
        return path;
    }

    private static void printResult(String name, SearchResult result) {
        System.out.println(name);
        System.out.println("  Path: " + String.join(" -> ", result.path));
        System.out.println("  Total cost: " + result.cost);
        System.out.println("  Expanded nodes: " + result.expandedOrder.size());
        System.out.println("  Expansion order: " + String.join(", ", result.expandedOrder));
    }

    private static void printSummary(SearchResult dijkstraResult, SearchResult aStarResult) {
        if (!dijkstraResult.path.equals(aStarResult.path) || dijkstraResult.cost != aStarResult.cost) {
            System.out.println("Result summary");
            System.out.println("  The algorithms produced different results, which means the heuristic should be reviewed.");
            return;
        }

        System.out.println("Result summary");
        System.out.println("  Both algorithms found the same optimal path on this graph.");
        int difference = dijkstraResult.expandedOrder.size() - aStarResult.expandedOrder.size();

        if (difference > 0) {
            System.out.println("  A* expanded " + difference + " fewer node(s) than Dijkstra.");
        } else if (difference == 0) {
            System.out.println("  A* expanded the same number of nodes as Dijkstra on this graph.");
        } else {
            System.out.println("  A* expanded more nodes than Dijkstra on this graph.");
        }
    }

    private static class GraphScenario {
        private final String name;
        private final String heuristicNote;
        private final Map<String, Map<String, Integer>> graph;
        private final Map<String, Coordinate> positions;

        private GraphScenario(
            String name,
            String heuristicNote,
            Map<String, Map<String, Integer>> graph,
            Map<String, Coordinate> positions
        ) {
            this.name = name;
            this.heuristicNote = heuristicNote;
            this.graph = graph;
            this.positions = positions;
        }
    }

    private static class Coordinate {
        private final double x;
        private final double y;

        private Coordinate(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    private static class NodeScore {
        private final String node;
        private final int cost;
        private final double priority;

        private NodeScore(String node, int cost, double priority) {
            this.node = node;
            this.cost = cost;
            this.priority = priority;
        }
    }

    private static class SearchResult {
        private final List<String> path;
        private final int cost;
        private final List<String> expandedOrder;

        private SearchResult(List<String> path, int cost, List<String> expandedOrder) {
            this.path = path;
            this.cost = cost;
            this.expandedOrder = expandedOrder;
        }
    }
}