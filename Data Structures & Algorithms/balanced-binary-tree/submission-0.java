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

    boolean[] res = {true};
    public boolean isBalanced(TreeNode root) {
        if (root == null) {
            return true;
        }
        int lh = height(root.left) + 1;
        int lr = height(root.right) + 1;
        if (res[0]) res[0] = Math.abs(lh-lr) < 2;
        return res[0];
    }

    int height(TreeNode node){
        if (node == null) {
            return 0;
        }
        int lh = height(node.left) + 1;
        int lr = height(node.right) + 1;
        if (res[0]) res[0] = Math.abs(lh-lr) < 2;
        return Math.max(lh, lr);
    }
}
