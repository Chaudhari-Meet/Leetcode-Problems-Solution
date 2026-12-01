class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for(int num : stones){
            maxHeap.offer(num);
        }
        while(maxHeap.size() > 1){
            int n1 = maxHeap.poll();
            int n2 = maxHeap.poll();
            maxHeap.offer(Math.abs(n1-n2));
        }
        return maxHeap.peek();
    }
}