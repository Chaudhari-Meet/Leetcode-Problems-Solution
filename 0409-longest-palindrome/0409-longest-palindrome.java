class Solution {
    public int longestPalindrome(String s) {
        HashSet<Character> chars = new HashSet<>();
        int count=0;
        for(char c : s.toCharArray()){
            if(chars.contains(c)){
                chars.remove(c);
                count+=2;
            }else{
                chars.add(c);
            }
        }
        if(!chars.isEmpty()){
            count+=1;
        }
        return count;
    }
}