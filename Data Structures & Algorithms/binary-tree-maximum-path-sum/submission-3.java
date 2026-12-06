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
        if (node == null) {
            return 0;
        }
        int nval = node.val;
        int lmax = Math.max(0, max(node.left));
        int rmax = Math.max(0, max(node.right));
        int oneside = Math.max(lmax+nval, rmax+nval);
        res[0] = Math.max(res[0], nval+lmax+rmax);
        return nval + Math.max(lmax, rmax);
    }
}
