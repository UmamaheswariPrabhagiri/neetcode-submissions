

class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numbers = new HashSet<>();

        // Put all numbers in the set. Duplicates are ignored.
        for (int num : nums) {
            numbers.add(num);
        }

        int longest = 0;

        for (int num : numbers) {
            // If num - 1 exists, num is in the middle of a sequence.
            // Skip it; we'll count the sequence from its beginning.
            if (!numbers.contains(num - 1)) {
                int current = num;
                int length = 1;

                // Count consecutive numbers after num.
                while (numbers.contains(current + 1)) {
                    current++;
                    length++;
                }

                longest = Math.max(longest, length);
            }
        }

        return longest;
    }
}