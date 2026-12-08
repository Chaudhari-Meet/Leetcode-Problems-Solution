class Solution {
    public int findJudge(int n, int[][] trust) {
        int[] scores = new int[n+1];
        Arrays.fill(scores , 0);
        for(int i=0;i<trust.length;i++){
            scores[trust[i][0]]--;
            scores[trust[i][1]]++;
        }
        for(int i=1;i<=n;i++){
            if(scores[i] == n-1){
                return i;
            }
        }
        return -1;
    }
}