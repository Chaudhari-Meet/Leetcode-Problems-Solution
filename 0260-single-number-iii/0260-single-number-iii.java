class Solution {
    public int[] singleNumber(int[] nums) {
        int prod = 0;
        for(int i : nums){
            prod ^= i;
        }
        int zero = 0;
        int ones = 0;
        int d = (prod & (-prod));
        for(int p : nums){
            if((p & d) != 0){
                ones ^= p;
            }else{
                zero ^= p;
            }
        }
        return new int[]{ones,zero};
    }
}