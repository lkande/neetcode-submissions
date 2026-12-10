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
        if (root == null && subRoot == null) {
            return true;
        } else if (root == null) {
            return false;
        } else if (subRoot == null) {
            return false;
        }
/*        if(root.size() < subRoot.size()) {
            TreeNode temp = root;
            root = subRoot;
            subRoot = temp;
        }*/
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node.val == subRoot.val) {
                 boolean result = (subRoot.left == null || isEqual(node.left, subRoot.left)) 
                    && (subRoot.right == null || isEqual(node.right, subRoot.right));
                if (result) {
                    return true;
                }
            }
            if (node.left != null) queue.add(node.left);
            if (node.right != null) queue.add(node.right);
        }
        return false;
    }

    boolean isEqual(TreeNode root, TreeNode subRoot) {
        if (root == null && subRoot == null) {
            return true;
        } else if (root == null) {
            return false;
        } else if (subRoot == null) {
            return false;
        }
        return root.val == subRoot.val && (isEqual(root.left, subRoot.left)) 
                    && (isEqual(root.right, subRoot.right));
    }
}
