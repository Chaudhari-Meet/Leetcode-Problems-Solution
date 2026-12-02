class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> MaxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for(int i : nums){
            MaxHeap.offer(i);
        }
        for(int j=0;j<k-1;j++){
            MaxHeap.poll();
        }
        return MaxHeap.peek();
    }
}