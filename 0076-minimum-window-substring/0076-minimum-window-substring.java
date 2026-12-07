class Solution {
    public String minWindow(String s, String t) {
        if(s.length() < t.length()){
            return "";
        }
        int[] needed = new int[128];
        for(char ch : t.toCharArray()){
            needed[ch]++;
        }

        int i=0;
        int j=0;
        int required = t.length();
        int minLen = Integer.MAX_VALUE;
        int minIndex = 0;
        while(j < s.length()){
            char r = s.charAt(j);
            if(needed[r] > 0){
                required--;
            }
            needed[r]--;
            j++;

            while(required == 0){
                if(j-i < minLen){
                    minLen = j-i;
                    minIndex = i;
                }
                char l = s.charAt(i);
                needed[l]++;
                if(needed[l] > 0){
                    required++;
                }
                i++;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(minIndex, minIndex + minLen);
    }
}