import java.util.*;

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int l = nums.length;
        if (l == 1) {
            return 0;
        }

        long[] ps = new long[l];
        ps[0] = nums[0];
        for (int i = 1; i < l; i++) {
            ps[i] = ps[i - 1] + nums[i];
        }

        long[] ss = new long[l];
        ss[l - 1] = 0;
        for (int i = l - 2; i >= 0; i--) {
            ss[i] = ss[i + 1] + nums[i + 1];
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= l; i++) {
            long leftAvg = ps[i - 1] / i;
            long rightAvg = (i == l) ? 0 : ss[i - 1] / (l - i);
            long diff = Math.abs(leftAvg - rightAvg);
            result.add((int) diff);
        }

        return result.indexOf(Collections.min(result));
    }
}