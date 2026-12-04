class NumArray {
    int[] prefix ;
    public NumArray(int[] nums) {
        prefix = new int[nums.length+1];
        for (int i = 1; i <= nums.length; i++) {
            prefix[i] = nums[i - 1] + prefix[i - 1];
        }
    }
    
    public int sumRange(int left, int right) {
        if (left < 0 || right >= prefix.length - 1 || left > right) {
            return -1;
        } else {
            return prefix[right + 1] - prefix[left];
        }
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */