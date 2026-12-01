import java.util.*;

class Solution {
    public int[] maxSubsequence(int[] nums, int k) {
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        for (int i = 0; i < nums.length; i++) {
            minHeap.offer(new int[]{nums[i], i});
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        int[][] topK = new int[k][2];
        for (int i = 0; i < k; i++) {
            topK[i] = minHeap.poll();
        }

        Arrays.sort(topK, (a, b) -> Integer.compare(a[1], b[1]));
        
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = topK[i][0];
        }

        return result;
    }
}