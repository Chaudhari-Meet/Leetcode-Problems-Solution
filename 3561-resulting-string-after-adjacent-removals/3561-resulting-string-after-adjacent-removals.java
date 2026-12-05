class Solution {
    public String resultingString(String s) {
        Deque<Character> deque = new ArrayDeque<>();
        
        for (char c : s.toCharArray()) {
            if (!deque.isEmpty()) {
                int diff = Math.abs(deque.peekLast() - c);
                if (diff == 1 || diff == 25) {
                    deque.pollLast();
                    continue;
                }
            }
            deque.offerLast(c);
        }
        
        StringBuilder sb = new StringBuilder();
        while (!deque.isEmpty()) {
            sb.append(deque.pollFirst());
        }
        return sb.toString();
    }
}