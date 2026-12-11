class Solution {
    public int alternateDigitSum(int n) {
        Deque<Integer> queue = new ArrayDeque<>();
        int i = 0;
        int sum = 0;
        while(n!=0){
            int rem = n % 10;
            queue.offer(rem);
            n=n/10;
        }
        while(!queue.isEmpty()){
            int num = queue.pollLast();
            if(i%2==0){
                sum+=num;
            }else{
                sum-=num;
            }
            i--;
        }
        return sum;
    }
}