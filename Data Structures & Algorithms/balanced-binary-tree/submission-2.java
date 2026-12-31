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
    public boolean isBalanced(TreeNode root) {
        int[] maxDepthAndBalance = maxDepthAndBalance(root);
        return maxDepthAndBalance[1] == 1;
    }

    private int[] maxDepthAndBalance(TreeNode root) {
        if (root == null) {
            return new int[]{0, 1};
        }
        int[] leftDepthBalance = maxDepthAndBalance(root.left);
        int[] rightDepthBalance = maxDepthAndBalance(root.right);
        boolean isBalanced = (Math.abs(leftDepthBalance[0] - rightDepthBalance[0]) <= 1) && (leftDepthBalance[1] == 1 && rightDepthBalance[1] == 1);
        return new int[]{Math.max(leftDepthBalance[0], rightDepthBalance[0]) + 1, isBalanced ? 1 : 0};
    }
}
