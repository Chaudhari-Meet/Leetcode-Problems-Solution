class Solution {
    public int lengthOfLongestSubstring(String s) {
         int maxLength = 0;
        int start = 0;
        int end = 0;
        int n = s.length();
        int[] lastSeen = new int[256];
        Arrays.fill(lastSeen, -1);
        while (end < n) {
            char currentChar = s.charAt(end);
            if (lastSeen[currentChar] >= start) {
                start = lastSeen[currentChar] + 1;
            }
            maxLength = Math.max(maxLength, end - start + 1);
            lastSeen[currentChar] = end;
            end++;
        }
        return maxLength;
    }
}