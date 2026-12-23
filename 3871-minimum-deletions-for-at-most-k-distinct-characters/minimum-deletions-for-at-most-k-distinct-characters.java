class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (char curr : s.toCharArray()) {
            map.put(curr, map.getOrDefault(curr, 0) + 1);
        }

        ArrayList<Integer> arr = new ArrayList<>();
        for (int value : map.values()) {
            arr.add(value);
        }
        
        int ans = 0;
        Collections.sort(arr);
        
        int rem = Math.max(0, arr.size() - k);
        for (int i = 0; i < rem; i++) {
            ans += arr.get(i);
        }
        
        return ans;
    }
}