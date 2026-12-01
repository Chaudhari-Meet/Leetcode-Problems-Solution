class Solution {
    public int[] rearrangeBarcodes(int[] barcodes) {
        int n=barcodes.length;
        Map<Integer,Integer> CodeCount = new HashMap<>();
        for(int num : barcodes){
            CodeCount.put(num,CodeCount.getOrDefault(num,0) + 1);
        }
        PriorityQueue<Integer> maxCount = new PriorityQueue<>((a, b) -> CodeCount.get(b) - CodeCount.get(a));
        maxCount.addAll(CodeCount.keySet());
        int i=0;
        int[] result = new int[n];
        while(!maxCount.isEmpty()){
            int code = maxCount.poll();
            int freq = CodeCount.get(code);
            while(freq-->0){
                if(i>=n) i=1;
                result[i] = code;
                i+=2;
            }
        }
        return result;
    }
}