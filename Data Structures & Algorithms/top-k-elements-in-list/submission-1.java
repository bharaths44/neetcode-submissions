class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequencies = new HashMap<>();

        for (int num : nums) {
            frequencies.put(num, frequencies.getOrDefault(num, 0) + 1);
        }

        List<List<Integer>> buckets = new ArrayList<>(nums.length + 1);
        for (int i = 0; i <= nums.length; i++) {
            buckets.add(new ArrayList<>());
        }

        for (Map.Entry<Integer, Integer> entry : frequencies.entrySet()) {
            int num = entry.getKey();
            int frequency = entry.getValue();
            buckets.get(frequency).add(num);
        }

        int[] ans = new int[k];
        int numbersCollected = 0;

        // Visit the buckets from highest frequency to lowest.
        for (int frequency = nums.length; frequency >= 1; frequency--) {
            List<Integer> numbersWithThisFrequency = buckets.get(frequency);

            // Copy each number from this bucket into the answer.
            for (int num : numbersWithThisFrequency) {
                ans[numbersCollected] = num;
                numbersCollected++;

                if (numbersCollected == k) {
                    return ans;
                }
            }
        }
        return ans;
    }
}