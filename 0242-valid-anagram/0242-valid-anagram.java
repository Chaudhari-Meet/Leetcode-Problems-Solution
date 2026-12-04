class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        int[] sarr = new int[26];
        int[] tarr = new int[26];
        char[] one = s.toCharArray();
        char[] two = t.toCharArray();

        for(char c : one){
            sarr[c - 'a']++;
        }
        for(char c : two){
            tarr[c - 'a']++;
        }

        for(int i =0 ; i<sarr.length; i++){
            if(sarr[i] != tarr[i]){
                return false;
            }
        }
        return true;
    }
}