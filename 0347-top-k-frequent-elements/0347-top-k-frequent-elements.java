class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        

        HashMap<Integer, Integer> map=new HashMap<>();
       for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> a[1] - b[1]);
             // 3. Add pairs to heap
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            int num = entry.getKey();
            int freq = entry.getValue();

            pq.offer(new int[]{num, freq});

            if (pq.size() > k) {
                pq.poll();
            }
        }

        // 4. Get answer
        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = pq.poll()[0];
        }

        return result;
    
        
    }
}