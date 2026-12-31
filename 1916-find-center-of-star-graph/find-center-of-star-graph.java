import java.util.HashMap;
import java.util.Map;

class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer, Integer> map = new HashMap<>();
        
        for (int[] curr : edges) {
            map.put(curr[0], map.getOrDefault(curr[0], 0) + 1);
            map.put(curr[1], map.getOrDefault(curr[1], 0) + 1);
        }
        
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == map.size() - 1) {
                return entry.getKey();
            }
        }
        
        return -1;
    }
}