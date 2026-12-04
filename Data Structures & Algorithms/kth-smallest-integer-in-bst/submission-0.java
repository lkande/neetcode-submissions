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
    public int kthSmallest(TreeNode root, int k) {
        int[] val = new int[2];
        val[0] = k;
        dfs(root, val);
        return val[1];
    }

    void dfs(TreeNode node, int[] val) {
        if (node == null) {
            return;
        }
        dfs(node.left, val);
        val[0] -= 1;
        if (val[0] == 0) {
            val[1] = node.val;
            return;
        }
        dfs(node.right, val);
    }
}
