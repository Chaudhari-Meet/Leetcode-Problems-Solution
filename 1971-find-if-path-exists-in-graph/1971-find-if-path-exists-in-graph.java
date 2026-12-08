class Solution {
    public boolean dfs(List<List<Integer>> g , boolean[] visited , int s , int d){
        if(s == d ){
            return true;
        }
        visited[s] = true;
        for(int n : g.get(s)){
            if(!visited[n]){
                if(dfs(g,visited,n,d)){
                    return true;
                }
            }
        }
        return false;
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if(source==destination){return true;}
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean[] visited = new boolean[n];
        return dfs(adj,visited,source,destination);
    }
}