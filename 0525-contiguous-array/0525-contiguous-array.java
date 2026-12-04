class Solution {
    public int findMaxLength(int[] nums) {
        Map<Integer,Integer> count_Max = new HashMap<>();
        count_Max.put(0,-1);

        int total = 0;
        int maxl = 0;
        for(int i=0;i<nums.length;i++){
            total += (nums[i] == 0) ? -1 : 1;

            if(count_Max.containsKey(total)){
                maxl = Math.max(maxl , i - count_Max.get(total));
            }else{
                count_Max.put(total,i);
            }
        }
        return maxl;
    }
}