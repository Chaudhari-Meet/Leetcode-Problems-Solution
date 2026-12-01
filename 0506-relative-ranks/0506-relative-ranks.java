class Solution {
    public String[] findRelativeRanks(int[] score) {
        int size = score.length;
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        HashMap<Integer,String> com = new HashMap<>();
        String[] result = new String[size];
        for(int num : score){
            maxHeap.offer(num);
        }
        int rank = 1;
        while(!maxHeap.isEmpty()){
            com.put(maxHeap.poll(),String.valueOf(rank));
            rank += 1;
        }

        for(int i=0;i<size;i++){
            result[i] = com.get(score[i]);
            if(result[i].equals("1")){
                result[i] = "Gold Medal";
            }else if(result[i].equals("2")){
                result[i] = "Silver Medal";
            }else if(result[i].equals("3")){
                result[i] = "Bronze Medal";
            }else{
                continue;
            }
        }
        return result;
    }
}