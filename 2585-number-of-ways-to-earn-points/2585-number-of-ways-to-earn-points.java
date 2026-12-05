class Solution {
    public int waysToReachTarget(int target, int[][] types) {
        int MOD = 1000000007;
        int[] dp = new int[target + 1];
        dp[0] = 1;
        for(int i=0;i<types.length;i++){
            int count = types[i][0];
            int marks = types[i][1];
            int[] new_dp = new int[target+1];
            for(int j=0;j<=target;j++){
                for(int k=0;k<= count && k*marks <= j;k++){
                    new_dp[j] = (new_dp[j] + dp[j - k * marks]) % MOD;;
                }
            }
            dp = new_dp;
        }
        return dp[target];
    }
}