class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer,Integer> dup = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(dup.containsKey(nums[i])){
                if(Math.abs(i - dup.get(nums[i])) <= k){
                    return true;
                }else{
                    dup.put(nums[i],i);
                }
            }else{
                dup.put(nums[i],i);
            }
        }
        return false;
    }
}