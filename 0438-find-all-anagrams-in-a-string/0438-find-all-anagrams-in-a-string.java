class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int[] pcount = new int[26];
        int[] wcount = new int[26];
        List<Integer> result = new ArrayList<>();
        if (s.length() < p.length()) return result;
        for(int i=0;i<p.length();i++){
            pcount[p.charAt(i) - 'a']++;
            wcount[s.charAt(i) - 'a']++;
        }
        if(Arrays.equals(pcount,wcount)){
            result.add(0);
        }
        for(int i=p.length();i<s.length();i++){
            wcount[s.charAt(i) - 'a']++;
            wcount[s.charAt(i - p.length()) - 'a']--;

            if (Arrays.equals(pcount, wcount)) {
                result.add(i - p.length() + 1);
            }
        }
        return result;
    }
}