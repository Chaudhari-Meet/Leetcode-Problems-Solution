class Solution {
    public int longestSubarray(int[] nums) {
        int length = nums.length;
        if (length <= 2) {
            return length;
        }
        int i = 0;
        int res = 2;
        List<int[]> list = new ArrayList<>();
        int[] pre = new int[] { -1, -1 };
        while (i < length) {
            int count = 1;
            while (i < length - 1 && nums[i] <= nums[i + 1]) {
                count++;
                i++;
            }
            list.add(new int[] { i - count + 1, i });
            res = Math.max(res, count + (i - count + 1 != 0 || i != length - 1 ? 1 : 0));
            if (pre[0] != pre[1] && count != 1) {
                int a = nums[pre[1] - 1];
                int b = nums[pre[1]];
                int c = nums[i - count + 1];
                int d = nums[i - count + 2];
                if (b <= d || a <= c) {
                    res = Math.max(res, i - pre[0] + 1);
                }
            }
            pre[0] = i - count + 1;
            pre[1] = i;
            i++;
        }
        return res;
    }
}