class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> MinHeap = new PriorityQueue<>();
        for(int i : nums){
            MinHeap.offer(i);
            if(MinHeap.size() > k){
                MinHeap.poll();
            }
        }
        return MinHeap.peek();
    }
}