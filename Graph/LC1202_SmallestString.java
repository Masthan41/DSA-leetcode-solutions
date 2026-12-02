/*
LeetCode 1202 - Smallest String With Swaps
Approach: Use Union-Find to group indices that can be swapped, then sort the characters in each group. After sorting, we can place the characters back in their respective indices to form the smallest string.
Time Complexity: O(n * α(n)) where α is the inverse Ackermann function
Space Complexity: O(n) as we are using additional space for the parent and rank arrays, as well as the map to store indices in each group.
*/

import java.util.*;

class LC1202_SmallestString {
    int[] parent;
    int[] rank;

    int find(int x) {
        if (x == parent[x])
            return x;

        return parent[x] = find(parent[x]);
    }

    void Union(int x, int y) {
        int x_parent = find(x);
        int y_parent = find(y);

        if (x_parent == y_parent)
            return;

        if (rank[x_parent] > rank[y_parent]) {
            parent[y_parent] = x_parent;
        } else if (rank[x_parent] < rank[y_parent]) {
            parent[x_parent] = y_parent;
        } else {
            parent[x_parent] = y_parent;
            rank[y_parent]++;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++)
            parent[i] = i;

        // Union for all pairs
        for (List<Integer> p : pairs)
            Union(p.get(0), p.get(1));

        // root -> indices in a group
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < n; i++)
            map.computeIfAbsent(find(i), k -> new ArrayList<>()).add(i);

        char[] res = s.toCharArray();
        for (List<Integer> indices : map.values()) {
            char[] chars = new char[indices.size()];
            for (int k = 0; k < indices.size(); k++)
                chars[k] = s.charAt(indices.get(k));

            Arrays.sort(chars);

            for (int k = 0; k < indices.size(); k++)
                res[indices.get(k)] = chars[k];
        }
        return new String(res);
    }

    public static void main(String[] args) {
        LC1202_SmallestString obj = new LC1202_SmallestString();
        List<List<Integer>> pairs = new ArrayList<>();
        pairs.add(Arrays.asList(0, 3));
        pairs.add(Arrays.asList(1, 2));
        System.out.println(obj.smallestStringWithSwaps("dcab", pairs));

        pairs.clear();
        pairs.add(Arrays.asList(0, 3));
        pairs.add(Arrays.asList(1, 2));
        pairs.add(Arrays.asList(0, 2));
        System.out.println(obj.smallestStringWithSwaps("dcab", pairs));

        pairs.clear();
        pairs.add(Arrays.asList(0, 1));
        System.out.println(obj.smallestStringWithSwaps("cba", pairs));
    }
}
