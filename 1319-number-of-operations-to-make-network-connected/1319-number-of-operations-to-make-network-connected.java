class Solution {
    public int find(int n , int[] p){
        if(n == p[n]) return n;
        return p[n] = find(p[n],p);
    }
    public boolean union(int i , int j , int[] p , int[] r){
        int pi = find(i,p);
        int pj = find(j,p);
        if(pi==pj) return false;
        if(r[pi]<r[pj]){
            p[pi] = pj;
        }else if(r[pj]<r[pi]){
            p[pj] = pi;
        }else{
            p[pj] = pi;
            r[pi]++;
        }
        return true;
    }
    public int makeConnected(int n, int[][] connections) {
        int len = connections.length;
        if(len < n-1) return -1;
        int[] parent = new int[n];
        int[] rank = new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        int c=n;
        for(int[] pairs : connections){
            if(union(pairs[0],pairs[1],parent,rank)){
                c--;
            }
        }
        return c-1;
    }
}