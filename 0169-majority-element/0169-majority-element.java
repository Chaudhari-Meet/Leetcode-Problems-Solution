class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i : nums){
            map.merge(i,1,Integer :: sum);
        }
        int m = Collections.max(map.values());
        int ans = 0;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == m) {
                ans = entry.getKey();
                break;
            }
        }
    return ans;
    }
}