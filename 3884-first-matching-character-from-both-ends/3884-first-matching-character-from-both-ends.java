class Solution {
    public int firstMatchingIndex(String s) {
        int i=0;
        int j=s.length() - 1;
        char[] ch = s.toCharArray();
        while(i<=j){
            if(ch[i] == ch[j]){
                return i;
            }
            i++;
            j--;
        }
        return -1;
    }
}