class Solution {
    public void sortColors(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        int index=0;
        for (int num = 0; num < 3; num++) {
            for (int i = 0; i < map.getOrDefault(num, 0); i++) {
                nums[index++]=num;
            }
        }
    }
}