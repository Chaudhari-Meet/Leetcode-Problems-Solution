class Solution {
    public boolean isCovered(int[][] ranges, int left, int right) {
        for(int i = left; i <= right; i++)
        {
               boolean ans = false;
                for(int[] j : ranges)
                {
                    if(i >= j[0] && i <= j[1])
                    {
                        ans = true;
                        break;
                    }
                }
            if(!ans)
            {
                return false;
            }
        }
       
     
     return true;
        
    }
}