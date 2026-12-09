class Solution { 
    public int Cal_Bit_Solution(int a, int b , int c){
        StringBuilder sb = new StringBuilder();
        String ba = Integer.toBinaryString(a);
        sb.append(ba);
        String bb = Integer.toBinaryString(b);
        sb.append(bb);
        String bc = Integer.toBinaryString(c);
        sb.append(bc);
        return Integer.parseInt(sb.toString(),2);
    }
    public int maxGoodNumber(int[] nums) {
        int x = nums[0];
        int y = nums[1];
        int z = nums[2];
        return IntStream.of(
            Cal_Bit_Solution(x,y,z),
            Cal_Bit_Solution(x,z,y),
            Cal_Bit_Solution(y,x,z),
            Cal_Bit_Solution(y,z,x),
            Cal_Bit_Solution(z,x,y),
            Cal_Bit_Solution(z,y,x)
        ).max().getAsInt();
    }
}