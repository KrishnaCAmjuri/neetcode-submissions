/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        HashMap<Node, Node> oldToNewMap = new HashMap<>();
        return cloneGraph_dfs(node, oldToNewMap);
    }

    private Node cloneGraph_dfs(Node node, HashMap<Node, Node> oldToNewMap) {
        if (node == null) {
            return null;
        }
        if (oldToNewMap.containsKey(node)) {
            return oldToNewMap.get(node);
        }
        Node copiedNode = new Node(node.val);
        oldToNewMap.put(node, copiedNode);
        for (int i = 0; i < node.neighbors.size(); i++) {
            copiedNode.neighbors.add(cloneGraph_dfs(node.neighbors.get(i), oldToNewMap));
        }
        return oldToNewMap.get(node);
    }
}