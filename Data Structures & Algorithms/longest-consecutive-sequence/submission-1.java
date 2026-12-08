public class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numbers = new HashSet<>();
        for (int number : nums) {
            numbers.add(number);
        }

        int longestStreak = 0;

        for (int number : numbers) {
            // If the previous number exists, this sequence starts earlier.
            if (number != Integer.MIN_VALUE && numbers.contains(number - 1)) {
                continue;
            }

            int currentNumber = number;
            int currentStreak = 1;

            // Count forward from the start of the sequence.
            while (currentNumber != Integer.MAX_VALUE
                    && numbers.contains(currentNumber + 1)) {
                currentNumber++;
                currentStreak++;
            }

            longestStreak = Math.max(longestStreak, currentStreak);
        }

        return longestStreak;
    }
}