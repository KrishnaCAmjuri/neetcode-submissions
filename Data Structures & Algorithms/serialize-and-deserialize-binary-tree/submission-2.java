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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
            if (root == null) {
                return "";
            }
            StringBuilder stringBuilder = new StringBuilder();
            Queue<TreeNode> bfsQueue = new LinkedList<>();
            bfsQueue.add(root);
            stringBuilder.append(String.format(":%d", root.val));
            while (!bfsQueue.isEmpty()) {
                TreeNode current = bfsQueue.poll();
                if (current.left != null || current.right != null) {
                    TreeNode left = current.left;
                    stringBuilder.append("_");
                    if (left != null) {
                        bfsQueue.add(left);
                        stringBuilder.append(String.format("%d:%d", current.val, left.val));
                    } else {
                        stringBuilder.append(String.format("%d:", current.val));
                    }
                    TreeNode right = current.right;
                    stringBuilder.append("_");
                    if (right != null) {
                        bfsQueue.add(right);
                        stringBuilder.append(String.format("%d:%d", current.val, right.val));
                    } else {
                        stringBuilder.append(String.format("%d:", current.val));
                    }
                }
            }
            return stringBuilder.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
     if (data.isEmpty()) {
                return null;
            }
            String[] nodeDataArray = data.split("_");
            TreeNode root = null;
            Queue<TreeNode> bfsQueue = new LinkedList<>();
            String[] parentChild = nodeDataArray[0].split(":");
            String child = parentChild[1];
            int childValue = Integer.parseInt(child);
            root = new TreeNode(childValue);
            bfsQueue.add(root);
            int currentIndex = 1;
            boolean leftSet = false;
            while (!bfsQueue.isEmpty() && currentIndex < nodeDataArray.length) {
                TreeNode currentNode = bfsQueue.peek();
                String currentData = nodeDataArray[currentIndex];
                String[] parentChildData = currentData.split(":");
                int parentData = Integer.parseInt(parentChildData[0]);
                if (currentNode.val != parentData) {
                    leftSet = false;
                    while (currentNode.val != parentData) {
                        bfsQueue.poll();
                        currentNode = bfsQueue.peek();
                    }
                }
                TreeNode childNode = null;
                if (parentChildData.length > 1 && !parentChildData[1].isEmpty()) {
                    int childData = Integer.parseInt(parentChildData[1]);
                    childNode = new TreeNode(childData);
                    bfsQueue.add(childNode);
                }
                if (!leftSet) {
                    currentNode.left = childNode;
                    leftSet = true;
                } else {
                    currentNode.right = childNode;
                    leftSet = false;
                }
                currentIndex += 1;
            }
            return root;
    }
}
