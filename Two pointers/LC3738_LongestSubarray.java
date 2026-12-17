/*
LeetCode 3738 - Longest Non-Decreasing Subarray after changing at most one element
Approach: Use a two-pointer technique to find the longest non-decreasing subarray in the array. First, we check for the longest non-decreasing sequence without any changes. Then, we explore the possibility of merging two sequences by changing one element to create a longer non-decreasing sequence.
Time Complexity: O(n) where n is the length of the input array. We traverse the array multiple times, but each traversal is linear.
Space Complexity: O(1) as we only use a constant amount of extra space for variables.
*/

class LC3738_LongestSubarray {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int prevSubarrayLen = 0;
        int i = 0;

        int result = 1;

        while (i < n) {
            int j = i;
            while (j + 1 < n && nums[j] <= nums[j + 1])
                j++;

            int len = j - i + 1;

            // Increase by +1
            result = Math.max(result, Math.min(len + 1, n));

            // explore merging
            if (i >= 2) {
                boolean changeLeft = (nums[i - 2] <= nums[i]);

                boolean changeCurr = (i + 1 < n) && (nums[i - 1] <= nums[i + 1]);

                if (changeLeft || changeCurr) {
                    result = Math.max(result, prevSubarrayLen + len);
                }
            }

            prevSubarrayLen = len;
            i = j + 1;
        }
        return result;
    }

    public static void main(String[] args) {
        LC3738_LongestSubarray solution = new LC3738_LongestSubarray();
        int[] nums = { 1, 2, 3, 4, 5 };
        int result = solution.longestSubarray(nums);
        System.out.println("Longest non-decreasing subarray length after at most one change: " + result);
    }
}
