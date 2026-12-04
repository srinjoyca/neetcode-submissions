/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {  
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
            if (root == null) {
            return false;
        }
        
        // Check if the trees match starting from the current node
        if (check(root, subRoot)) {
            return true;
        }
        
        // Otherwise, check the left and right subtrees of root
        return check(root.left, subRoot) || isSubtree(root.right, subRoot);

    }
    public boolean check(TreeNode root, TreeNode subRoot) {
// Both nodes are null -> identical
        if (root == null && subRoot == null) {
            return true;
        }
        // One is null and the other is not -> not identical
        if (root == null || subRoot == null) {
            return false;
        }
        return root.val == subRoot.val && check(root.left, subRoot.left) && check(root.right, subRoot.right);
    }
}
