class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                int num = ch - '0';
                sb.append((char) (s.charAt(i - 1) + num));
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}
