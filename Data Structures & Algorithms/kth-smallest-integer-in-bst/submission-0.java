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
        List<Integer> arr = new ArrayList<>();
        dfsKthSmallest(root, arr);
        if (k <= arr.size()) {
            return arr.get(k - 1);
        } else {
            return -1;
        }
    }

    private void dfsKthSmallest(TreeNode node, List<Integer> arr) {
        if (node == null) {
            return;
        }
        dfsKthSmallest(node.left, arr);
        arr.add(node.val);
        dfsKthSmallest(node.right, arr);
    }
}
