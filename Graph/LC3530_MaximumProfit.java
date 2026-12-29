/*
LeetCode 3530 - Maximum Profit from Valid Topological Order in DAG
Approach: Use DFS to traverse the graph starting from the suspicious method k. Mark all reachable methods as suspicious and decrement their in-degrees. After the DFS, check if any suspicious method has a non-zero in-degree, which indicates that it cannot be removed. If any such method exists, return all methods; otherwise, return the list of non-suspicious methods.
Time Complexity: O(V + E) where V is the number of methods (nodes) and E is the number of invocations (edges)
Space Complexity: O(V) for the adjacency list, in-degree array, and suspicious array
*/


import java.util.*;

class LC3530_MaximumProfit {
    private int[] memo = new int[1 << 22];

    private int solve(int mask, int n, int[] indegree, int[][] adj, int[] score) {
        if (mask == (1 << n) - 1)
            return 0;

        if (memo[mask] != -1)
            return memo[mask];

        int pos = Integer.bitCount(mask) + 1;
        int best = 0;

        for (int i = 0; i < n; i++) {
            if ((mask & (1 << i)) != 0)
                continue;

            if (indegree[i] != 0)
                continue;

            int[] children = adj[i];

            for (int child : children)
                indegree[child]--;

            best = Math.max(best, score[i] * pos + solve(mask | (1 << i), n, indegree, adj, score));

            for (int child : children)
                indegree[child]++;
        }

        return memo[mask] = best;
    }

    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] outDeg = new int[n];
        int[] indegree = new int[n];

        for (int[] edge : edges) {
            outDeg[edge[0]]++;
            indegree[edge[1]]++;
        }

        int[][] adj = new int[n][];
        for (int i = 0; i < n; i++)
            adj[i] = new int[outDeg[i]];

        int[] fill = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adj[u][fill[u]++] = v;
        }

        Arrays.fill(memo, -1);

        return solve(0, n, indegree, adj, score);
    }

    public static void main(String[] a) {
        LC3530_MaximumProfit solution = new LC3530_MaximumProfit();
        int n = 5;
        int[][] edges = { { 0, 1 }, { 0, 2 }, { 1, 3 }, { 2, 3 }, { 3, 4 } };
        int[] score = { 1, 2, 3, 4, 5 };
        int result = solution.maxProfit(n, edges, score);
        System.out.println(result);
    }
}