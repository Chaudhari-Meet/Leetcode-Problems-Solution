class Solution {
    public int largestRectangleArea(int[] heights) {
        int len = heights.length ;
        int[] left = new int[len];
        int[] right = new int[len];
        left[0] = 0 ;
        right[len-1] = len-1;

        Deque<Integer> stack1 = new ArrayDeque<>();
        stack1.offerLast(0);
        for(int i = 1;i<len;i++){
            while(!stack1.isEmpty() && heights[i] <= heights[stack1.peekLast()]){
                stack1.pollLast();
            }
            left[i] = (stack1.isEmpty()) ? 0 : stack1.peekLast()+1;
            stack1.offerLast(i);
        }
        Deque<Integer> stack2 = new ArrayDeque<>();
        stack2.offerLast(len-1);
        for(int i = len - 2 ; i>=0 ;i--){
            while(!stack2.isEmpty() && heights[i] <= heights[stack2.peekLast()]){
                stack2.pollLast();
            }
            right[i] = (stack2.isEmpty()) ? len - 1 : stack2.peekLast() - 1;
            stack2.offerLast(i);
        }
        int maxVal = Integer.MIN_VALUE ;
        for(int i = 0;i<len;i++){
            int value = (right[i] - left[i] + 1) * heights[i] ;
            maxVal = Math.max(maxVal,value);
        }
        return maxVal;
    }
}