import java.util.AbstractList;
class Solution {
        List<List<Integer>> res;
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        return new AbstractList<List<Integer>>(){
            public List<Integer> get(int index){
                init();
                return res.get(index);
            }
            public int size(){
                init();
                return res.size();
            }
            private void init(){
                if(res != null){
                    return;
                }
                res = new ArrayList<>();
                backtrack(target,0,new ArrayList<>());
            }
            private void backtrack(int targetValue, int start, List<Integer> current){
                if(targetValue == 0){
                    res.add(new ArrayList<>(current));
                    return;
                }
                for(int i=start; i<candidates.length; i++){
                    if(candidates[i] > targetValue){
                        continue;
                    }
                    current.add(candidates[i]);
                    backtrack(targetValue - candidates[i],i,current);
                    current.remove(current.size() -1);
                }
            }
        };
    }
}