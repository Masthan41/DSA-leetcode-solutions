/*
LeetCode 2097 - Valid Arrangement of Pairs
Approach: Use a graph-based approach to find an Eulerian path in a directed graph. The pairs represent directed edges, and we need to find a path that visits every edge exactly once. We can use Hierholzer's algorithm to construct the Eulerian path.

Time Complexity: O(E + V), where E is the number of edges (pairs) and V is the number of vertices (unique nodes in pairs). The DFS traversal visits each edge and vertex once.
Space Complexity: O(E + V), for storing the adjacency list and the Eulerian path.
*/

import java.util.*;

class LC2097_ValidArrangements {
    // Adjacency list to represent the graph
    private Map<Integer, List<Integer>> adj = new HashMap<>();
    // List to store the Eulerian path
    private List<Integer> eulerPath = new ArrayList<>();

    // Recursive DFS function to find the Eulerian path
    private void dfs(int node) {
        while (adj.containsKey(node) && !adj.get(node).isEmpty()) {
            int nextNode = adj.get(node).remove(adj.get(node).size() - 1); // Remove the edge after visiting
            dfs(nextNode); // Recursive DFS call
        }
        eulerPath.add(node); // Add node to Euler path after all edges are visited
    }

    public int[][] validArrangement(int[][] pairs) {
        // Step-1: Build adjacency list and calculate in-degree & out-degree
        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();

        for (int[] edge : pairs) {
            int u = edge[0];
            int v = edge[1];

            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
            outdegree.put(u, outdegree.getOrDefault(u, 0) + 1);
            indegree.put(v, indegree.getOrDefault(v, 0) + 1);
        }

        // Step-2: Find the start node of the Eulerian path
        int startNode = pairs[0][0]; // default start node
        for (int node : adj.keySet()) {
            if (outdegree.getOrDefault(node, 0) - indegree.getOrDefault(node, 0) == 1) {
                startNode = node; // Node with outdegree > indegree by 1
                break;
            }
        }

        // Step-3: Perform DFS from the start node to find the Eulerian path
        dfs(startNode);

        // Step-4: Build the result from the Eulerian path
        Collections.reverse(eulerPath);
        int[][] result = new int[eulerPath.size() - 1][2];
        for (int i = 0; i < eulerPath.size() - 1; i++) {
            result[i][0] = eulerPath.get(i);
            result[i][1] = eulerPath.get(i + 1);
        }
        return result;
    }

    public static void main(String[] args) {
        LC2097_ValidArrangements solution = new LC2097_ValidArrangements();
        int[][] pairs = { { 1, 2 }, { 2, 3 }, { 3, 4 }, { 4, 1 } };
        int[][] result = solution.validArrangement(pairs);
        for (int[] edge : result) {
            System.out.println(Arrays.toString(edge));
        }
    }
}