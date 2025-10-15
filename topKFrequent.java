import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // Create a HashMap to store the frequency of each number
        Map<Integer, Integer> frequencyMap = new HashMap<>();

        // Count the frequency of each number
        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }
        
        // Create a PriorityQueue to store elements based on their frequency
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[1], a[1]));

        // Add elements along with their frequency to the PriorityQueue
        for (int key : frequencyMap.keySet()) {
            pq.add(new int[]{key, frequencyMap.get(key)});
        }
        
        // Extract top k frequent elements from the PriorityQueue
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            int[] element = pq.poll();
            result[i] = element[0];
        }

        return result;
    }
}
