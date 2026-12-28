/* LeetCode 1448 - Good Nodes in Binary Tree
Approach: Use DFS to traverse the tree, keeping track of the maximum value encountered so far.
Time Complexity: O(n) where n is the number of nodes in the tree
Space Complexity: O(h) where h is the height of the tree (recursion stack)
*/

public class LC1448_GoodNodes {
    public int findGoodNodes(TreeNode root, int ans, int currMax) {
        if (root == null) {
            return 0;
        }

        int rootAns = 0;
        if (root.val >= currMax) {
            currMax = root.val;
            rootAns = 1;
        }

        int leftAns = findGoodNodes(root.left, ans, currMax);
        int rightAns = findGoodNodes(root.right, ans, currMax);

        return rootAns + leftAns + rightAns;
    }

    public int goodNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return findGoodNodes(root, 0, Integer.MIN_VALUE);
    }

    public static void main(String[] args) {
        LC1448_GoodNodes solution = new LC1448_GoodNodes();
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(1);
        root.right = new TreeNode(4);
        root.left.left = new TreeNode(3);
        root.right.left = new TreeNode(1);
        root.right.right = new TreeNode(5);

        int result = solution.goodNodes(root);
        System.out.println("Number of good nodes: " + result); // Output: 4
    }
}
