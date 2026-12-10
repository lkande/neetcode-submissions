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

    int[] res = new int[1];
    public int maxPathSum(TreeNode root) {
        res[0] = Integer.MIN_VALUE;
        // global max var
        // max left
        // max right
        // + curr
        // -ve -> -ve ignore less
        // -ve -> + ignore -
        max(root);
        return res[0];
    }

    int max(TreeNode node) {
        if (node.left == null && node.right == null) {
            res[0] = Math.max(res[0], node.val);
            return node.val;
        }
        int lmax = Integer.MIN_VALUE;
        int rmax = Integer.MIN_VALUE;
        int sum = 0;
        int nval = node.val;
        if (node.left != null) {
            lmax = max(node.left);
            sum += lmax;
        }
        if (node.right != null) {
            rmax = max(node.right);
            sum += rmax;
        }
        int oneside = Math.max(lmax+nval, rmax+nval);
        res[0] = Math.max(Math.max(Math.max(res[0], sum+node.val), nval), oneside);
        return Math.max(Math.max(lmax+nval, rmax+nval), nval);
    }
}
