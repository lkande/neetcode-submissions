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
/*        int[] val = new int[2];
        val[0] = k;
        dfs(root, val);
        return val[1];
*/
        int[] counter = {0};
        return dfs2(root, counter, k);
    }
    int dfs2(TreeNode node, int[] val, int k) {
        if (node == null) {
            return -1;
        }
        int left = dfs2(node.left, val, k);
        if (left != -1) {
            return left;
        }
        val[0]++;
        if (val[0] == k) {
            return node.val;
        }
        int right = dfs2(node.right, val, k);
        return right;
    }


/*    void dfs(TreeNode node, int[] val) {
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
*/
}
