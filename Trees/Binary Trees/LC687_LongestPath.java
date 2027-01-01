/*
LeetCode 687 - Longest Univalue Path
Approach: Use DFS to traverse the tree and calculate the longest path with the same value. For each node, we check its left and right children. If they have the same value as the current node, we increment the path length. We keep track of the maximum path length found during the traversal.
Time Complexity: O(n) where n is the number of nodes in the tree, as we visit each node once.
Space Complexity: O(h) where h is the height of the tree, due to the recursion stack.
*/

class LC687_LongestPath {
    int maxPath = 0;

    public int findPath(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int left = findPath(root.left);
        int right = findPath(root.right);

        int leftPath = 0;
        int rightPath = 0;

        if (root.left != null && root.val == root.left.val) {
            leftPath = left + 1;
        }
        if (root.right != null && root.val == root.right.val) {
            rightPath = right + 1;
        }

        maxPath = Math.max(maxPath, leftPath + rightPath);
        return Math.max(leftPath, rightPath);
    }

    public int longestUnivaluePath(TreeNode root) {
        findPath(root);
        return maxPath;
    }

    public static void main(String[] a) {
        LC687_LongestPath obj = new LC687_LongestPath();
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(4);
        root.right = new TreeNode(5);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(1);
        root.right.right = new TreeNode(5);

        System.out.println(obj.longestUnivaluePath(root));
    }
}