/*
LeetCode 1992 - Find All Groups of Farmland
Approach: Use a depth-first search (DFS) to find all connected components of 1s in the grid. For each component, track the minimum and maximum row and column indices to determine the boundaries of the farmland group.

Time Complexity: O(V + E), where V is the number of vertices (cells in the grid) and E is the number of edges (connections between adjacent cells).
Space Complexity: O(V) for the stack used in DFS and the list to store the results.
*/

import java.util.*;

class LC1992_FindAllGroups {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> ans = new ArrayList<>();

        int[] dr = { -1, 1, 0, 0 };
        int[] dc = { 0, 0, -1, 1 };

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {

                    int minRow = i;
                    int minCol = j;
                    int maxRow = i;
                    int maxCol = j;

                    Stack<int[]> st = new Stack<>();

                    st.push(new int[] { i, j });
                    land[i][j] = 0;

                    while (!st.isEmpty()) {

                        int[] curr = st.pop();

                        int r = curr[0];
                        int c = curr[1];

                        minRow = Math.min(minRow, r);
                        minCol = Math.min(minCol, c);
                        maxRow = Math.max(maxRow, r);
                        maxCol = Math.max(maxCol, c);

                        for (int k = 0; k < 4; k++) {

                            int nr = r + dr[k];
                            int nc = c + dc[k];

                            if (nr >= 0 && nr < m &&
                                    nc >= 0 && nc < n &&
                                    land[nr][nc] == 1) {

                                st.push(new int[] { nr, nc });
                                land[nr][nc] = 0;
                            }
                        }
                    }

                    ans.add(new int[] {
                            minRow, minCol, maxRow, maxCol
                    });
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }

    public static void main(String[] a) {
        LC1992_FindAllGroups solution = new LC1992_FindAllGroups();
        int[][] land = {
                { 1, 0, 0 },
                { 0, 1, 1 },
                { 0, 1, 1 }
        };
        int[][] result = solution.findFarmland(land);
        System.out.println("Farmland groups:");
        for (int[] group : result) {
            System.out.println("[" + group[0] + ", " + group[1] + ", " + group[2] + ", " + group[3] + "]");
        }
    }
}