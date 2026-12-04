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
    
    public boolean isValidBST(TreeNode root) {
        if (root == null) {
            return true;
        }
        return isValidBST(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public boolean isValidBST(TreeNode root, int left, int right) {
        if (root == null) {
            return true;
        }
        if (!(left < root.val && root.val < right)) {
            return false;
        }
        return isValidBST(root.left, left, root.val) && isValidBST(root.right, root.val, right);
    }

/*
    int[] check = {Integer.MIN_VALUE};
    public boolean isValidBST(TreeNode root) {
        if (root == null) {
            return true;
        }
        boolean left = isValidBST(root.left);
        if (check[0] < root.val) {
            check[0] = root.val;
        } else {
            return false;
        }
        boolean right = isValidBST(root.right);
        return left && right;
    }

    int max(TreeNode root) {
        if (root == null) {
            return Integer.MIN_VALUE;
        }
        int left = max(root.left);
        int right = min(root.right);
        return Math.max(Math.max(left, right), root.val);
    }
    int min(TreeNode root) {
        if (root == null) {
            return Integer.MAX_VALUE;
        }
        int left = max(root.left);
        int right = min(root.right);
        return Math.min(Math.min(left, right), root.val);
    }
    */
}
