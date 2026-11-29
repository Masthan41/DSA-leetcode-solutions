class LC2076_RestrictedRequests {
    int[] parent;
    int[] rank;

    int find(int x) {
        if (x == parent[x])
            return x;

        return parent[x] = find(parent[x]);
    }

    void union(int x, int y) {
        int xParent = find(x);
        int yParent = find(y);

        if (xParent == yParent)
            return;

        if (rank[xParent] > rank[yParent]) {
            parent[yParent] = xParent;
        } else if (rank[xParent] < rank[yParent]) {
            parent[xParent] = yParent;
        } else {
            parent[xParent] = yParent;
            rank[yParent]++;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            boolean canBeFriends = true;

            // If they're in different groups
            if (rootU != rootV) {
                for (int[] restriction : restrictions) {
                    int rootX = find(restriction[0]);
                    int rootY = find(restriction[1]);

                    // One restricted person is in U's group, the other in V's group
                    if ((rootX == rootU && rootY == rootV) || (rootX == rootV && rootY == rootU)) {
                        canBeFriends = false;
                        break;
                    }
                }
            }
            if (canBeFriends)
                union(u, v);

            result[i] = canBeFriends;
        }
        return result;
    }

    public static void main(String a[]) {
        LC2076_RestrictedRequests obj = new LC2076_RestrictedRequests();
        // Test the friendRequests method
        int n = 5;
        int[][] restrictions = { { 0, 1 }, { 2, 3 } };
        int[][] requests = { { 0, 2 }, { 1, 3 }, { 0, 1 }, { 2, 4 } };
        boolean[] result = obj.friendRequests(n, restrictions, requests);
        for (boolean b : result) {
            System.out.println(b);
        }
    }
}