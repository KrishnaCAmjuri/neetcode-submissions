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
    public int maxPathSum(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int[] result = new int[]{root.val};
        maxPathSumDFS(root, result);
        return result[0];
    }

    private int maxPathSumDFS(TreeNode root, int[] result) {
        if (root == null) {
            return 0;
        }

        int leftMax = Math.max(maxPathSumDFS(root.left, result), 0);
        int rightMax = Math.max(maxPathSumDFS(root.right, result), 0);

        result[0] = Math.max(leftMax + root.val + rightMax, result[0]);

        return root.val + Math.max(leftMax, rightMax);
    }
}
