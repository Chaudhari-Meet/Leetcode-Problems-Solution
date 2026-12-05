class Solution {
    public int numTilings(int n) {
        if(n==1){
            return 1;
        }else if(n==2){
            return 2;
        }else if(n==3){
            return 5;
        }
        long a = 1;
        long b = 2;
        long c = 5;
        int MOD = 1000000007;
        for(int i=4;i<=n;i++){
            long d = (2*c + a) % MOD ;
            a=b;
            b=c;
            c=d;
        }
        return (int)c;
    }
}