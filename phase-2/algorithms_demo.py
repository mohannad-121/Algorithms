from __future__ import annotations

import heapq
import math
from dataclasses import dataclass


GRAPH = {
    "A": {"B": 4, "C": 2},
    "B": {"A": 4, "C": 1, "D": 5},
    "C": {"A": 2, "B": 1, "D": 8, "E": 10},
    "D": {"B": 5, "C": 8, "E": 2, "F": 6},
    "E": {"C": 10, "D": 2, "F": 2, "G": 3},
    "F": {"D": 6, "E": 2, "H": 2},
    "G": {"E": 3, "H": 2},
    "H": {"F": 2, "G": 2},
}


POSITIONS = {
    "A": (0, 4),
    "B": (2, 6),
    "C": (2, 3),
    "D": (5, 5),
    "E": (6, 2),
    "F": (8, 4),
    "G": (8, 1),
    "H": (10, 3),
}


@dataclass
class SearchResult:
    path: list[str]
    cost: float
    expanded_order: list[str]


def reconstruct_path(previous: dict[str, str | None], start: str, goal: str) -> list[str]:
    current = goal
    path = []
    while current is not None:
        path.append(current)
        current = previous[current]
    path.reverse()

    if not path or path[0] != start:
        return []
    return path


def dijkstra(graph: dict[str, dict[str, int]], start: str, goal: str) -> SearchResult:
    distances = {node: math.inf for node in graph}
    previous = {node: None for node in graph}
    visited = set()
    expanded_order: list[str] = []

    distances[start] = 0
    priority_queue: list[tuple[float, str]] = [(0, start)]

    while priority_queue:
        current_distance, node = heapq.heappop(priority_queue)
        if node in visited:
            continue

        visited.add(node)
        expanded_order.append(node)

        if node == goal:
            break

        for neighbor, weight in graph[node].items():
            new_distance = current_distance + weight
            if new_distance < distances[neighbor]:
                distances[neighbor] = new_distance
                previous[neighbor] = node
                heapq.heappush(priority_queue, (new_distance, neighbor))

    return SearchResult(
        path=reconstruct_path(previous, start, goal),
        cost=distances[goal],
        expanded_order=expanded_order,
    )


def euclidean_heuristic(node: str, goal: str) -> float:
    x1, y1 = POSITIONS[node]
    x2, y2 = POSITIONS[goal]
    return math.hypot(x2 - x1, y2 - y1)


def a_star(graph: dict[str, dict[str, int]], start: str, goal: str) -> SearchResult:
    g_score = {node: math.inf for node in graph}
    previous = {node: None for node in graph}
    visited = set()
    expanded_order: list[str] = []

    g_score[start] = 0
    priority_queue: list[tuple[float, str]] = [(euclidean_heuristic(start, goal), start)]

    while priority_queue:
        _, node = heapq.heappop(priority_queue)
        if node in visited:
            continue

        visited.add(node)
        expanded_order.append(node)

        if node == goal:
            break

        for neighbor, weight in graph[node].items():
            tentative_g = g_score[node] + weight
            if tentative_g < g_score[neighbor]:
                g_score[neighbor] = tentative_g
                previous[neighbor] = node
                f_score = tentative_g + euclidean_heuristic(neighbor, goal)
                heapq.heappush(priority_queue, (f_score, neighbor))

    return SearchResult(
        path=reconstruct_path(previous, start, goal),
        cost=g_score[goal],
        expanded_order=expanded_order,
    )


def format_path(path: list[str]) -> str:
    return " -> ".join(path)


def print_result(name: str, result: SearchResult) -> None:
    print(f"{name}")
    print(f"  Path: {format_path(result.path)}")
    print(f"  Total cost: {result.cost}")
    print(f"  Expanded nodes: {len(result.expanded_order)}")
    print(f"  Expansion order: {', '.join(result.expanded_order)}")


def main() -> None:
    start = "A"
    goal = "H"

    dijkstra_result = dijkstra(GRAPH, start, goal)
    a_star_result = a_star(GRAPH, start, goal)

    print("Phase 2 executable comparison: Dijkstra vs A*")
    print(f"Start node: {start}")
    print(f"Goal node: {goal}")
    print()

    print_result("Dijkstra's Algorithm", dijkstra_result)
    print()
    print_result("A* Search Algorithm", a_star_result)
    print()

    if dijkstra_result.path == a_star_result.path and dijkstra_result.cost == a_star_result.cost:
        print("Result summary")
        print("  Both algorithms found the same optimal path on this graph.")
        print(
            "  A* is expected to be more selective because it uses a heuristic toward the goal."
        )


if __name__ == "__main__":
    main()