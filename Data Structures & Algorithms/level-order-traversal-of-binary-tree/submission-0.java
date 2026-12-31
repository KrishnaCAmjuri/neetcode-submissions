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
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        List<List<Integer>> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            int currentQueueSize = queue.size();
            List<Integer> resultAtThisLevel = new ArrayList<>();
            for (int i = 0; i < currentQueueSize; i++) {
                TreeNode current = queue.poll();
                if (current != null) {
                    resultAtThisLevel.add(current.val);
                    queue.add(current.left);
                    queue.add(current.right);
                }
            }
            if (!resultAtThisLevel.isEmpty()) {
                result.add(resultAtThisLevel);
            }
        }
        return result;
    }
}
