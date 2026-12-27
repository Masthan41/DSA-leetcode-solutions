/* LeetCode 1302 - Deepest Leaves Sum
Approach: Use DFS to traverse the tree, keeping track of the maximum depth and the sum of values at that depth.

Time Complexity: O(n) where n is the number of nodes in the tree
Space Complexity: O(h) where h is the height of the tree (recursion stack)
*/


class LC1302_LeavesSum {
    int maxDepth = 0;
    int sum = 0;

    public int findSum(TreeNode root, int curr) {
        if (root == null) {
            return 0;
        }

        if (root != null) {
            if (curr > maxDepth) {
                sum = 0;
                maxDepth = curr;
            }
        }

        if (curr == maxDepth) {
            sum += root.val;
        }

        findSum(root.left, curr + 1);
        findSum(root.right, curr + 1);

        return sum;
    }

    public int deepestLeavesSum(TreeNode root) {
        if (root == null) {
            return 0;
        }
        findSum(root, 1);
        return sum;
    }

    public static void main(String[] args) {
        LC1302_LeavesSum obj = new LC1302_LeavesSum();
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(6);
        root.left.left.left = new TreeNode(7);
        root.right.right.right = new TreeNode(8);

        System.out.println(obj.deepestLeavesSum(root)); // Output: 15 (7 + 8)
    }
}
