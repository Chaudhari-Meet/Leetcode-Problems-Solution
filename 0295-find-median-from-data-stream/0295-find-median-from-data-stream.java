class MedianFinder {
    PriorityQueue<Integer> LMaxH = new PriorityQueue<>();
    PriorityQueue<Integer> RMinH = new PriorityQueue<>(Collections.reverseOrder());

    public MedianFinder() {
        
    }
    
    public void addNum(int num) {
        LMaxH.offer(num);
        RMinH.offer(LMaxH.poll());
        if(RMinH.size() > LMaxH.size()){
            LMaxH.offer(RMinH.poll());
        }
    }
    
    public double findMedian() {
        if(LMaxH.size() > RMinH.size()){
            return LMaxH.peek();
        }
        return (LMaxH.peek() + RMinH.peek())/ 2.0;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */