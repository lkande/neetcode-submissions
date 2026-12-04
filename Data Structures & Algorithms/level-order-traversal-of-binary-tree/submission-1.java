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


    public List<List<Integer>> levelOrder(TreeNode root) {
        if (root == null) {
            return Collections.emptyList();
        }
        ArrayDeque<TreeNode> one = new ArrayDeque<>();
        one.add(root);
        List<List<Integer>> res = new ArrayList<>();
        while(!one.isEmpty()) {
            List<Integer> resSub = new ArrayList<>();
            for (int i = one.size()-1; i >= 0; i--) {
                TreeNode node = one.pop();
                resSub.add(node.val);
                if(node.left != null) one.add(node.left);
                if(node.right != null) one.add(node.right);
            }
            res.add(resSub);
        }
        return res;
    }

/*
    public List<List<Integer>> levelOrder(TreeNode root) {
        if (root == null) {
            return Collections.emptyList();
        }
        ArrayDeque<TreeNode> one = new ArrayDeque<>();
        ArrayDeque<TreeNode> two = new ArrayDeque<>();
        one.add(root);
        List<List<Integer>> res = new ArrayList<>();
        while(!one.isEmpty() || !two.isEmpty()) {
            if (one.isEmpty()) {
                ArrayDeque<TreeNode> temp = two;
                two = one;
                one = temp;
            }
            res.add(getLevel(one, two));
        }
        return res;
    }

    List<Integer> getLevel(ArrayDeque<TreeNode> one, ArrayDeque<TreeNode> two) {
        List<Integer> res = new ArrayList<>();
        while(!one.isEmpty()) {
            TreeNode node = one.pop();
            res.add(node.val);
            if(node.left != null) two.add(node.left);
            if(node.right != null) two.add(node.right);
        }
        return res;
    } */
}
