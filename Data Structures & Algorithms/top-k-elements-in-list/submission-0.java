class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        // Step 1: count how many times each number appears
        Map<Integer, Integer> count = new HashMap<>();
        for (int n : nums) {
            count.merge(n, 1, Integer::sum);
        }

        // Step 2: min-heap ordered by frequency (least frequent on top)
        PriorityQueue<Integer> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(count.get(a), count.get(b)));

        for (int n : count.keySet()) {
            pq.add(n);
            if (pq.size() > k) {
                pq.poll();            // remove the least frequent, so only k remain
            }
        }

        // Step 3: the heap now holds the k most frequent numbers
        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            res[i] = pq.poll();
        }
        return res;
    }
}