class Solution {
    public int find(int node, int[] parent) {
        if (parent[node] == node) {
            return node;
        }
        // Path compression: attach node directly to its ultimate root
        return parent[node] = find(parent[node], parent);
    }

    public boolean union(int u, int v, int[] parent, int[] rank) {
        int rootU = find(u, parent);
        int rootV = find(v, parent);

        if (rootU == rootV) {
            return false; // Already in the same province
        }

        if (rank[rootU] < rank[rootV]) {
            parent[rootU] = rootV;
        } else if (rank[rootV] < rank[rootU]) {
            parent[rootV] = rootU;
        } else {
            parent[rootV] = rootU;
            rank[rootU]++;
        }
        return true; // Two provinces merged into one
    }

    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int[] parent = new int[n];
        int[] rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        int provinces = n;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (isConnected[i][j] == 1) {
                    if (union(i, j, parent, rank)) {
                        provinces--;
                    }
                }
            }
        }

        return provinces;
    }
}