/*
LeetCode 236 - Lowest Common Ancestor of Binary Tree
Approach: Use a recursive DFS approach to traverse the binary tree. If the current node is null or matches either of the target nodes (p or q), return the current node. Recursively search for p and q in the left and right subtrees. If both left and right recursive calls return non-null values, it means p and q are found in different subtrees, so return the current node as the LCA. If only one side returns a non-null value, propagate that value up the recursion stack.

Time Complexity: O(n) where n is the number of nodes in the binary tree, as we may visit each node once.
Space Complexity: O(h) as the recursion stack can go as deep as the height of the tree, which is h.
*/

class LC236_LowestCommonAncestor {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) {
            return root;
        }

        TreeNode leftN = lowestCommonAncestor(root.left, p, q);
        TreeNode rightN = lowestCommonAncestor(root.right, p, q);

        if (leftN != null && rightN != null) {
            return root;
        }

        if (leftN != null) {
            return leftN;
        }
        if (rightN != null) {
            return rightN;
        }
        return null;
    }

    public static void main(String[] args) {
        LC236_LowestCommonAncestor solution = new LC236_LowestCommonAncestor();
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(5);
        root.right = new TreeNode(1);
        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);
        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);

        TreeNode p = root.left; // Node with value 5
        TreeNode q = root.right; // Node with value 1

        TreeNode lca = solution.lowestCommonAncestor(root, p, q);
        System.out.println(lca.val); // Output: 3
    }
}
