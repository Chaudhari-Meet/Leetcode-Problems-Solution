class Solution {
    public int find(int n , int[] p){
        if(n==p[n]) return n;
        return p[n] = find(p[n],p);
    }
    public boolean union(int i , int j , int[] p , int[] r){
        int pOfi = find(i,p);
        int pOfj = find(j,p);
        if(pOfi == pOfj){
            return false;
        }
        if(r[pOfi] < r[pOfj]){
            p[pOfi] = pOfj;
        }else if(r[pOfi] > r[pOfj]){
            p[pOfj] = pOfi;
        }else{
            p[pOfi] = pOfj;
            r[pOfj]++;
        }
        return true;
    }
    public int[] findRedundantConnection(int[][] edges) {
        int len = edges.length;
        int col = edges[0].length;
        int[] parent = new int[len+1];
        int[] rank = new int[len+1];
        for(int i=0;i<len;i++){
            parent[i]=i;
        }
        for(int[] pairs : edges){
            if(!union(pairs[0],pairs[1],parent,rank)){
                return pairs;
            }
        }
        return edges[len-1];
    }
}