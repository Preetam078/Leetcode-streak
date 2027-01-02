class Solution {
    public int secondHighest(String s) {
        PriorityQueue<Integer> queue = new PriorityQueue<>(Collections.reverseOrder());
        
        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                int digit = ch - '0';
                if (!queue.contains(digit)) {
                    queue.offer(digit);
                }
            }
        }
        
        if (queue.size() < 2) {
            return -1;
        }
        
        queue.poll(); 
        return queue.poll();
    }
}