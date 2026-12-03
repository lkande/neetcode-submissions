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
    List<Integer> rightView = new ArrayList<Integer>();

    public List<Integer> rightSideView(TreeNode root) {
        if (root == null) {
            return rightView;
        }
        rightView(root, 0);
        return rightView;
    }
    
    void rightView(TreeNode root, int depth) {
        if (root == null) {
            return;
        }
        if (rightView.size() == depth) {
            rightView.add(root.val);
        }
        rightView(root.right, depth+1);
        rightView(root.left, depth+1);
    }

}
