# Phase 2: Comparing Two Algorithms

![Visual comparison of Dijkstra and A*](algorithm-comparison.svg)

## Selected Algorithms

This phase compares two algorithms:

1. **Dijkstra's Algorithm** from the course topic of Graph Algorithms.
2. **A* Search Algorithm** from outside the course, under the broader topic of Pathfinding Algorithms.

These two algorithms are closely related because both are used to find paths in graphs. However, they differ in the way they guide the search toward the target.

## Runnable Demonstration

This phase now includes an executable Java example that runs both algorithms on selectable weighted graphs and prints:

- the shortest path,
- the total path cost,
- the number of expanded nodes,
- the order in which nodes were explored,
- and a short note explaining how the heuristic affected A* on the chosen graph.

### How to Run

From the repository root, run:

```powershell
javac phase-2/AlgorithmComparisonDemo.java
java -cp phase-2 AlgorithmComparisonDemo
```

Or use the one-command launcher:

```powershell
phase-2\run-demo.bat
```

In VS Code, you can also run the task named `Run Phase 2 Java Demo`.

### What the Demo Shows

- **Dijkstra's algorithm** expands nodes by the smallest known distance from the start.
- **A*** expands nodes by the score `f(n) = g(n) + h(n)` using a Euclidean-distance heuristic.
- **Graph 1** uses coordinates that make the heuristic informative, so A* usually expands fewer nodes.
- **Graph 2** uses a weaker coordinate layout, so A* still finds the optimal path but behaves more like Dijkstra.
- A terminal menu lets the instructor choose the graph, the start node, and the goal node during the presentation.
- A batch launcher compiles and runs the Java program automatically for a live classroom demo.

### Sample Output

```text
Choose a demo graph:
1. Campus Route Graph
2. Warehouse Route Graph
Enter choice: 1

Available nodes: A, B, C, D, E, F, G, H
Enter start node: A
Enter goal node: H

Graph: Campus Route Graph
Heuristic note: Euclidean distance is informative here, so A* tends to focus on the goal.

Dijkstra's Algorithm
    Path: A -> C -> B -> D -> E -> F -> H
    Total cost: 14
    Expanded nodes: 8
    Expansion order: A, C, B, D, E, F, G, H

A* Search Algorithm
    Path: A -> C -> B -> D -> E -> F -> H
    Total cost: 14
    Expanded nodes: 7
    Expansion order: A, C, B, D, E, F, H
```

### Demo Graphs

#### Graph 1: Campus Route Graph

- Uses a clean geometric layout.
- The Euclidean heuristic is close to the actual remaining distance.
- A* is more selective and usually explores fewer nodes.

#### Graph 2: Warehouse Route Graph

- Uses a layout where coordinates are less aligned with the cheapest weighted route.
- The Euclidean heuristic is weaker.
- A* still returns the optimal path, but often loses part of its speed advantage.

## Algorithm 1: Dijkstra's Algorithm

### Purpose

Dijkstra's algorithm finds the shortest path from one source node to all other nodes in a weighted graph, as long as all edge weights are non-negative.

### Main Idea

The algorithm always expands the node with the smallest currently known distance from the source. Each time a shorter path to a neighbor is found, the distance is updated.

### Pseudocode

```text
Dijkstra(Graph, source):
    for each vertex v in Graph:
        dist[v] <- infinity
        prev[v] <- null
    dist[source] <- 0

    create a priority queue Q
    insert (0, source) into Q

    while Q is not empty:
        (currentDist, u) <- extract-min(Q)

        if currentDist > dist[u]:
            continue

        for each edge (u, v) with weight w:
            alt <- dist[u] + w
            if alt < dist[v]:
                dist[v] <- alt
                prev[v] <- u
                insert (dist[v], v) into Q

    return dist, prev
```

### Complexity

- **Time complexity**: `O((V + E) log V)` using a priority queue.
- **Space complexity**: `O(V)`

### Strengths

- Guarantees the shortest path.
- Efficient on graphs with non-negative weights.
- Useful for road networks, routing, and network optimization.

### Limitations

- Does not handle negative edge weights correctly.
- Explores outward in all useful directions, even when the destination is known.

## Algorithm 2: A* Search Algorithm

### Purpose

A* is a pathfinding algorithm that finds a shortest path from a start node to a goal node while using a heuristic to guide the search toward the target.

### Main Idea

A* chooses the next node using:

`f(n) = g(n) + h(n)`

Where:

- `g(n)` is the exact cost from the start node to node `n`.
- `h(n)` is a heuristic estimate of the remaining cost from `n` to the goal.

If the heuristic is admissible, meaning it never overestimates the true remaining cost, A* still guarantees an optimal path.

### Pseudocode

```text
AStar(Graph, start, goal, heuristic):
    for each vertex v in Graph:
        g[v] <- infinity
        prev[v] <- null

    g[start] <- 0

    create a priority queue Open
    insert (heuristic(start), start) into Open

    while Open is not empty:
        (score, u) <- extract-min(Open)

        if u = goal:
            return g, prev

        for each edge (u, v) with weight w:
            tentative <- g[u] + w
            if tentative < g[v]:
                g[v] <- tentative
                prev[v] <- u
                f <- g[v] + heuristic(v)
                insert (f, v) into Open

    return failure
```

### Complexity

- **Worst-case time complexity**: Can approach `O((V + E) log V)` or more, depending on the heuristic and graph structure.
- **Space complexity**: Often high because many frontier nodes may be stored.

### Strengths

- Usually faster than Dijkstra when searching for one target.
- Focuses the search toward the goal.
- Very effective in maps, games, and robotics.

### Limitations

- Performance depends strongly on the quality of the heuristic.
- A poor heuristic can make it behave like Dijkstra.
- Requires domain knowledge to choose a good heuristic.

## Major Differences Between Dijkstra and A*

| Feature | Dijkstra's Algorithm | A* Search Algorithm |
|---|---|---|
| Category | Graph algorithm from the course | Pathfinding algorithm outside the course |
| Objective | Shortest path from source to all nodes, or to one target | Shortest path from start to a specific goal |
| Selection rule | Lowest current distance `g(n)` | Lowest estimated total cost `g(n) + h(n)` |
| Heuristic used | No | Yes |
| Optimality | Yes, for non-negative weights | Yes, if the heuristic is admissible |
| Search style | Broad and systematic | Directed toward the target |
| Best use case | General shortest-path problems | Targeted pathfinding problems |

## Conceptual Difference

The most important difference is that Dijkstra's algorithm uses only information already known from the source, while A* combines known cost with estimated future cost.

This means:

- Dijkstra is more general and simpler to justify mathematically.
- A* is usually more practical when there is one known destination and a good heuristic is available.

## Example of Heuristics in A*

For a city map or grid map, common heuristic choices include:

- **Euclidean distance** for straight-line movement.
- **Manhattan distance** for grid-based movement.

These heuristics help A* move toward the destination instead of searching unnecessary areas.

## Conclusion

Dijkstra's algorithm and A* are both important shortest-path algorithms, but they serve slightly different goals. Dijkstra is a classic graph algorithm that guarantees correct shortest paths without a heuristic. A* improves practical search efficiency by using a heuristic to guide exploration toward a target.

In summary, Dijkstra is a strong theoretical and general-purpose solution, while A* is often the better practical solution for focused pathfinding tasks. This makes them a valuable pair for comparison in an algorithms project.