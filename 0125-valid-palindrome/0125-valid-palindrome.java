class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder();
        for(char c : s.toCharArray()){
            if(Character.isLetterOrDigit(c)){
                sb.append(Character.toLowerCase(c));
            }
        }
        String filtered_str = sb.toString();
        int i = 0;
        int j = filtered_str.length() - 1;
        while(i<=j){
            if(filtered_str.charAt(i) != filtered_str.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}