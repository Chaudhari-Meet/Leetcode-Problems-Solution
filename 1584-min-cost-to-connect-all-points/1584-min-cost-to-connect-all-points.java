class Solution {
    class Edge {
        int weight;
        int u;
        int v;

        public Edge(int weight, int u, int v) {
            this.weight = weight;
            this.u = u;
            this.v = v;
        }
    }

    int[] parent;
    int[] rank;

    public int find(int node) {
        if (parent[node] == node) {
            return node;
        }
        return parent[node] = find(parent[node]); // Path compression
    }

    public boolean union(int u, int v) {
        int rootU = find(u);
        int rootV = find(v);
        if (rootU == rootV) {
            return false;
        }
        if (rank[rootU] < rank[rootV]) {
            parent[rootU] = rootV;
        } else if (rank[rootV] < rank[rootU]) {
            parent[rootV] = rootU;
        } else {
            parent[rootV] = rootU;
            rank[rootU]++;
        }
        return true;
    }

    public int kruskals(int V, List<Edge> edgeList) {
        // Sort edges ascending by Manhattan distance
        Collections.sort(edgeList, (a, b) -> Integer.compare(a.weight, b.weight));

        int mstCost = 0;
        int edgesUsed = 0;

        for (Edge e : edgeList) {
            if (union(e.u, e.v)) {
                mstCost += e.weight;
                edgesUsed++;
                if (edgesUsed == V - 1) {
                    break;
                }
            }
        }
        return mstCost;
    }

    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        if (n <= 1) return 0;
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        List<Edge> edgeList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int dist = Math.abs(points[i][0] - points[j][0]) 
                         + Math.abs(points[i][1] - points[j][1]);
                edgeList.add(new Edge(dist, i, j));
            }
        }
        return kruskals(n, edgeList);
    }
}