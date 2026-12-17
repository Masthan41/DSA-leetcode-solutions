/*
LeetCode 3872 - Longest Arithmetic Sequence after changing at most one element
Approach: Use a two-pointer technique to find the longest arithmetic subsequence in the array. First, we check for the longest arithmetic sequence without any changes. Then, we explore the possibility of merging two sequences by changing one element to create a longer arithmetic sequence.
Time Complexity: O(n) where n is the length of the input array. We traverse the array multiple times, but each traversal is linear.
Space Complexity: O(1) as we only use a constant amount of extra space for variables.
*/

class LC3872_LongestSequence {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int result = 3;

        int len = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2])
                len++;
            else
                len = 2;
            result = Math.max(result, Math.min(n, len + 1));
        }

        // Explore merge cases
        for (int i = 1; i + 1 < n; i++) {
            int gap = nums[i + 1] - nums[i - 1];
            if (gap % 2 != 0)
                continue;

            int d = gap / 2;
            if (nums[i] - nums[i - 1] == d)
                continue;

            int left = 1;
            for (int j = i - 1; j >= 1 && nums[j] - nums[j - 1] == d; j--)
                left++;

            int right = 1;
            for (int j = i + 1; j + 1 < n && nums[j + 1] - nums[j] == d; j++)
                right++;

            result = Math.max(result, left + 1 + right);
        }
        return result;
    }

    public static void main(String[] args) {
        LC3872_LongestSequence solution = new LC3872_LongestSequence();
        int[] nums = { 1, 3, 5, 7, 9 };
        int result = solution.longestArithmetic(nums);
        System.out.println("Longest arithmetic subsequence length: " + result);
    }
}