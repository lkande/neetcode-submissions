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
    public int diameterOfBinaryTree(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int[] res = new int[1];
        treeHeight(root, res);
        return res[0];
    }

    int treeHeight(TreeNode root, int[] res) {
        if (root == null) {
            return 0;
        }
        int dl = treeHeight(root.left, res);
        int dr = treeHeight(root.right, res);
        res[0] = Math.max(res[0], dl+dr);
        return Math.max(dl, dr) + 1;
    }
}
