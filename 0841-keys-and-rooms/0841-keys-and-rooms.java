class Solution {
    public void dfs(int node , boolean[] visited , List<List<Integer>> rooms){
        visited[node] = true;
        int size = rooms.get(node).size();
        for(int i=0;i<size;i++){
            int Node = rooms.get(node).get(i);
            if(!visited[Node]) dfs(Node,visited,rooms);
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] visited = new boolean[rooms.size()];
        dfs(0,visited,rooms);
        for(int i = 0;i<rooms.size();i++){
            if(!visited[i]){
                return false;
            }
        }
        return true;
    }
}