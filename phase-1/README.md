# Phase 1: Graph Algorithms

## Introduction

Graph algorithms are among the most important topics in computer science because many real-world problems can be modeled as graphs. A graph consists of a set of vertices, also called nodes, and a set of edges that describe relationships between those vertices. Examples include road networks, social networks, communication systems, and dependency graphs.

In this phase, the selected topic is **Graph Algorithms**. This category includes algorithms that explore graphs, find optimal paths, build minimum-cost connections, and detect structural properties.

## Why Graph Algorithms Matter

Graph algorithms are useful because they help solve problems such as:

- Finding whether two locations are connected.
- Determining the shortest route between places.
- Building the least expensive network connecting several points.
- Detecting cycles or unreachable nodes.
- Modeling scheduling, routing, and resource allocation problems.

## Main Problem Types and Solutions

### 1. Graph Traversal

Traversal algorithms systematically visit the vertices of a graph.

#### Breadth-First Search (BFS)

- **Idea**: Visit neighbors level by level.
- **Best for**: Unweighted shortest path, connectivity checks, and layer-based exploration.
- **Data structure used**: Queue.
- **Time complexity**: `O(V + E)`

#### Depth-First Search (DFS)

- **Idea**: Go as deep as possible before backtracking.
- **Best for**: Cycle detection, topological sorting, connected components, and backtracking problems.
- **Data structure used**: Stack or recursion.
- **Time complexity**: `O(V + E)`

### 2. Shortest Path Problems

These algorithms find the minimum-cost path between nodes.

#### Dijkstra's Algorithm

- **Idea**: Repeatedly choose the nearest unvisited vertex and relax its outgoing edges.
- **Best for**: Weighted graphs with non-negative edge weights.
- **Time complexity**: `O((V + E) log V)` with a priority queue.
- **Main advantage**: Efficient and reliable for many routing problems.

#### Bellman-Ford Algorithm

- **Idea**: Relax all edges repeatedly.
- **Best for**: Graphs that may contain negative edge weights.
- **Time complexity**: `O(VE)`
- **Main advantage**: Can detect negative cycles.

#### Floyd-Warshall Algorithm

- **Idea**: Use dynamic programming to compute shortest paths between every pair of vertices.
- **Best for**: All-pairs shortest path problems.
- **Time complexity**: `O(V^3)`
- **Main advantage**: Simple all-pairs solution for smaller dense graphs.

### 3. Minimum Spanning Tree Problems

A minimum spanning tree connects all vertices of a weighted graph using the smallest possible total edge cost.

#### Prim's Algorithm

- **Idea**: Expand the tree by repeatedly taking the minimum-weight edge from the current tree to a new vertex.
- **Best for**: Dense graphs or adjacency-matrix style representations.
- **Time complexity**: `O((V + E) log V)` with a priority queue.

#### Kruskal's Algorithm

- **Idea**: Sort edges by weight and keep adding the next smallest edge if it does not create a cycle.
- **Best for**: Sparse graphs.
- **Time complexity**: `O(E log E)`
- **Main tool**: Disjoint Set Union (Union-Find).

## Comparison of Common Graph Algorithm Solutions

| Problem | Algorithm | Key Idea | Strength |
|---|---|---|---|
| Traversal | BFS | Visit nodes level by level | Good for unweighted shortest path |
| Traversal | DFS | Explore deeply before backtracking | Good for structural analysis |
| Single-source shortest path | Dijkstra | Greedy relaxation with nearest node | Fast for non-negative weights |
| Single-source shortest path | Bellman-Ford | Repeated edge relaxation | Supports negative weights |
| All-pairs shortest path | Floyd-Warshall | Dynamic programming over intermediate nodes | Simple full-distance matrix |
| Minimum spanning tree | Prim | Grow one tree from a start node | Strong for dense graphs |
| Minimum spanning tree | Kruskal | Add safe minimum edges globally | Strong for sparse graphs |

## Practical Applications

- **Navigation systems**: Shortest route between cities.
- **Internet routing**: Efficient data transmission.
- **Social media**: Relationship and influence analysis.
- **Network design**: Building low-cost cable or power networks.
- **Project planning**: Modeling dependencies and task order.

## Conclusion

Graph algorithms provide different solutions depending on the structure of the problem. BFS and DFS are essential for exploration. Dijkstra, Bellman-Ford, and Floyd-Warshall solve shortest path problems under different assumptions. Prim and Kruskal solve the minimum spanning tree problem efficiently.

Among all algorithm families in the course, graph algorithms are especially powerful because they connect theory with many real-world applications. Their importance in routing, planning, and optimization makes them a strong and professional choice for this project.