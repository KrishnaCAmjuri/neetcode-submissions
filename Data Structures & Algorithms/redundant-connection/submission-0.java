class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int[] result = new int[2];
        UnionFind unionFind = new UnionFind(edges.length+1);
        for (int[] edge: edges) {
            if (!unionFind.union(edge[0], edge[1])) {
                result[0] = edge[0];
                result[1] = edge[1];
                return result;
            }
        }
        return result;
    }
}

public class UnionFind {

    private int[] parent;
    private int[] rank;

    public UnionFind(int size) {
        parent = new int[size];
        rank = new int[size];
        for (int i = 0; i < size; i++) {
            parent[i] = i;
            rank[i] = 1;
        }
    }

    public int find(int node) {
        int cur = node;
        while (cur != parent[cur]) { // Going two levels up in every iteration - path compression
            parent[cur] = parent[parent[cur]];
            cur = parent[cur];
        }
        return cur;
    }

    public boolean union(int u, int v) {
        int pu = find(u);
        int pv = find(v);
        if (pu == pv) {
            return false;
        }
        if (rank[pv] > rank[pu]) { // Swapping parent nodes.
            int temp = pu;
            pu = pv;
            pv = temp;
        }
        parent[pv] = pu;
        rank[pu] += rank[pv];
        return true;
    }
}

