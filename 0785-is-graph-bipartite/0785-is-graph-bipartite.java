class Solution {
    public boolean bfs(int start, int[] color, int[][] graph) {
        Deque<Integer> queue = new ArrayDeque<>();
        color[start] = 0;
        queue.offer(start);

        while (!queue.isEmpty()) {
            int node = queue.poll(); // Remove front element from queue

            for (int neighbour : graph[node]) {
                if (color[neighbour] == -1) {
                    // Uncolored: assign opposite color (0 -> 1, 1 -> 0) and enqueue
                    color[neighbour] = 1 - color[node];
                    queue.offer(neighbour);
                } else if (color[neighbour] == color[node]) {
                    // Already colored with the SAME color -> odd cycle -> not bipartite
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color, -1);
        for (int i = 0; i < n; i++) {
            if (color[i] == -1) {
                if (!bfs(i, color, graph)) {
                    return false;
                }
            }
        }
        return true;
    }
}