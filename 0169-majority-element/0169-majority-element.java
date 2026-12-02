class Solution {
    public int majorityElement(int[] nums) {
        int count=0,num=0;
        
        for(int i:nums){
            if(count<=0){
                num = i;
                count++;
            }
            else if(i==num) count++;
            else count--;
        }
        return num;
    }
}