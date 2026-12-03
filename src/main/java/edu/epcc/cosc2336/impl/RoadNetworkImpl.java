package edu.epcc.cosc2336.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import edu.epcc.cosc2336.ds.RoadNetwork;
import edu.epcc.cosc2336.model.Route;

/**
 * TODO (Part B3): implement a weighted directed graph with Dijkstra's
 * shortest-path algorithm.
 *
 * Representation:
 *   - Adjacency list. For each node, hold a list of outgoing edges
 *     (neighbor + weight). A road network with ~500 intersections and
 *     ~1,400 roads is sparse, so adjacency list beats adjacency matrix.
 *
 * addRoad:
 *   - oneWay == true  : add from -> to only.
 *   - oneWay == false : add BOTH from -> to AND to -> from.
 *
 * shortestPath:
 *   - Use Dijkstra with a min-priority queue keyed on current distance.
 *     You can (and should!) reuse your heap work from CallQueueImpl —
 *     this is the "dependency" question from Part A3.
 *   - Reconstruct the path from a prev[] array populated during the
 *     search.
 *   - Return Route.of(path, totalMinutes) on success.
 *   - Return Route.unreachable() when dest can't be reached.
 *   - When src == dest, return Route.of(List.of(src), 0.0).
 *
 * Testing hints (Part C1):
 *   - A one-way road must NOT be traversable backward.
 *   - An unreachable destination must return Route.unreachable().
*   - src == dest must return a path of length 1 and time 0.
 *   - Build a small hand-checked graph (the rubric specifically asks for
 *     a 6-node graph with a known shortest path).
 */
public class RoadNetworkImpl implements RoadNetwork {
    private final ArrayList<ArrayList<Edge>> adjacency =
            new ArrayList<>();

    private static class Edge {
        final int to;
        final double minutes;

        Edge(int to, double minutes) {
            this.to = to;
            this.minutes = minutes;
        }
    }

    private void ensureNode(int node) {
        while (adjacency.size() <= node) {
            adjacency.add(new ArrayList<>());
        }
    }

    @Override
    public void addRoad(int from, int to, double minutes,
                        boolean oneWay) {
        if (from < 0 || to < 0 ||
            minutes < 0 || !Double.isFinite(minutes)) {
            throw new IllegalArgumentException("Invalid road");
        }

        ensureNode(Math.max(from, to));

        adjacency.get(from).add(new Edge(to, minutes));

        if (!oneWay) {
            adjacency.get(to).add(new Edge(from, minutes));
        }
    }

    @Override
    public Route shortestPath(int src, int dest) {
        int n = adjacency.size();

        if (src < 0 || dest < 0 || src >= n || dest >= n) {
            return Route.unreachable();
        }

        double[] distance = new double[n];
        int[] previous = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(distance, Double.POSITIVE_INFINITY);
        Arrays.fill(previous, -1);

        distance[src] = 0;

        for (int i = 0; i < n; i++) {
            int current = -1;

            for (int j = 0; j < n; j++) {
                if (!visited[j] &&
                    (current == -1 ||
                    distance[j] < distance[current])) {
                    current = j;
                }
            }

            if (current == -1 ||
                distance[current] == Double.POSITIVE_INFINITY) {
                break;
            }

            visited[current] = true;

            if (current == dest) {
                break;
            }

            for (Edge edge : adjacency.get(current)) {
                double newDistance =
                        distance[current] + edge.minutes;

                if (!visited[edge.to] &&
                    newDistance < distance[edge.to]) {
                    distance[edge.to] = newDistance;
                    previous[edge.to] = current;
                }
            }
        }

        if (distance[dest] == Double.POSITIVE_INFINITY) {
            return Route.unreachable();
        }

        ArrayList<Integer> path = new ArrayList<>();

        for (int node = dest; node != -1;
            node = previous[node]) {
            path.add(node);
        }

        Collections.reverse(path);

        return Route.of(path, distance[dest]);
    }
}
