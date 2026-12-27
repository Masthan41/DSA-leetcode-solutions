/* LeetCode 1080 - Insufficient Nodes in the Root to Leaf Paths
Approach: Use DFS to traverse the tree, keeping track of the sum of values from the root to each node. If a node is a leaf and the sum is less than the limit, remove it. Otherwise, keep it.

Time Complexity: O(n) as we visit each node once
Space Complexity: O(h) where h is the height of the tree (recursion stack)
*/


class LC1080_InsufficientNodes {
    public TreeNode InsufficientSubsets(TreeNode root, int limit, int sum) {
        if (root == null) {
            return root;
        }

        if (root.left == null && root.right == null) {
            return root.val + sum < limit ? null : root;
        }

        sum += root.val;
        root.left = InsufficientSubsets(root.left, limit, sum);
        root.right = InsufficientSubsets(root.right, limit, sum);

        return root.left == null && root.right == null ? null : root;
    }

    public TreeNode sufficientSubset(TreeNode root, int limit) {
        return InsufficientSubsets(root, limit, 0);
    }

    public static void main(String a[]) {
        LC1080_InsufficientNodes obj = new LC1080_InsufficientNodes();
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        System.out.println(obj.sufficientSubset(root, 8));
    }
}