/* LeetCode 1123 - Lowest Common Ancestor of the Deepest Leaves
Approach: 1. Use DFS to find the maximum depth of the tree and store the depth of each node in a map. Again use DFS to find the lowest common ancestor of the deepest leaves by checking if the depth of the current node is equal to the maximum depth. If it is, return the node. Otherwise, recursively check the left and right subtrees. If both left and right subtrees return non-null values, then the current node is the LCA. If only one subtree returns a non-null value, return that value.

Time Complexity: O(n) as we visit each node twice (once for finding max depth and once for finding LCA)
Space Complexity: O(h) where h is the height of the tree (recursion stack)
*/

//This problem is same as leetcode 865. Smallest Subtree with all the Deepest Nodes

import java.util.*;

class LC1123_LCAofDeepestLeaves {
    int maxDepth = 0;
    Map<Integer, Integer> map = new HashMap<>();

    public void findMaxDepth(TreeNode root, int d) {
        if (root == null) {
            return;
        }

        maxDepth = Math.max(maxDepth, d);
        map.put(root.val, d);
        findMaxDepth(root.left, d + 1);
        findMaxDepth(root.right, d + 1);
    }

    public TreeNode lowestCommonAncestor(TreeNode root) {
        if (root == null || map.get(root.val) == maxDepth) {
            return root;
        }

        TreeNode left = lowestCommonAncestor(root.left);
        TreeNode right = lowestCommonAncestor(root.right);

        if (left != null && right != null) {
            return root;
        }
        return left == null ? right : left;
    }

    public TreeNode lcaDeepestLeaves(TreeNode root) {
        if (root == null) {
            return root;
        }

        findMaxDepth(root, 0);
        return lowestCommonAncestor(root);
    }

    public static void main(String[] args) {
        LC1123_LCAofDeepestLeaves solution = new LC1123_LCAofDeepestLeaves();

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(6);
        root.left.left.left = new TreeNode(7);

        TreeNode lca = solution.lcaDeepestLeaves(root);
        System.out.println("LCA of deepest leaves: " + (lca != null ? lca.val : "null"));
    }
}
