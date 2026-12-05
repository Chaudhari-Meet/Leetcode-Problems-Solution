class Solution {
    public int[] countBits(int n) {
        int[] result = new int[n+1];
        for(int i=0;i<=n;i++){
            result[i]=sum_bits(i);
        }
        return result;
    }
    int sum_bits(int n){
        int sum=0;
        while(n!=0){
            sum+=n%2;
            n=n/2;
        }
        return sum;
    }
}