/*
LeetCode 3500 - Minimum Cost to divide an Array Into Subarrays
Approach: Use dynamic programming to find the minimum cost of dividing the array into subarrays. We maintain a DP array where dp[i] represents the minimum cost to divide the subarray starting from index i to the end of the array. We use prefix sums to efficiently calculate the sum of costs and values for any subarray.

Time complexity: O(n^2) where n is the length of the input arrays, as we have a nested loop to calculate the minimum cost for each starting index.
Space complexity: O(n) for the DP array and prefix sums.
*/

class LC3500_MinimumCost {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n];
        long[] prefixCost = new long[n];

        prefixNums[0] = nums[0];
        prefixCost[0] = cost[0];
        for (int i = 1; i < n; i++) {
            prefixNums[i] = prefixNums[i - 1] + nums[i];
            prefixCost[i] = prefixCost[i - 1] + cost[i];
        }

        long[] dp = new long[n + 1];
        dp[n] = 0; // base case

        for (int l = n - 1; l >= 0; l--) {

            long costBeforeStart = (l > 0) ? prefixCost[l - 1] : 0;
            long remainingCostSum = prefixCost[n - 1] - costBeforeStart;

            long best = Long.MAX_VALUE;
            for (int r = l; r < n; r++) {
                long subarrayCostSum = prefixCost[r] - costBeforeStart;

                long currentCost = prefixNums[r] * subarrayCostSum + k * remainingCostSum;

                best = Math.min(best, currentCost + dp[r + 1]);
            }
            dp[l] = best;
        }
        return dp[0];
    }

    public static void main(String[] args) {
        LC3500_MinimumCost solution = new LC3500_MinimumCost();
        int[] nums = { 1, 2, 3 };
        int[] cost = { 10, 20, 30 };
        int k = 5;
        long result = solution.minimumCost(nums, cost, k);
        System.out.println("Minimum Cost: " + result);
    }
}
