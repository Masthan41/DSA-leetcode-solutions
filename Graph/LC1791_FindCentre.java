/*
LeetCode 1791 - Find Center of Star Graph
Approach: The center of a star graph is the node that appears in every edge.

Time Complexity: O(1) as we perform a constant number of comparisons.
Space Complexity: O(1) as we use a fixed amount of space for variables.
*/

class LC1791_FindCentre {
    public int findCenter(int[][] edge) {
        int first[] = { edge[0][0], edge[0][1] };
        int second[] = { edge[1][0], edge[1][1] };

        if (first[0] == second[0] || first[0] == second[1]) {
            return first[0];
        }
        return first[1];
    }

    public static void main(String[] args) {
        LC1791_FindCentre obj = new LC1791_FindCentre();
        int[][] edges = { { 1, 2 }, { 2, 3 }, { 4, 2 } };
        System.out.println(obj.findCenter(edges));
    }

}