/*
LeetCode 2256 - Minimum Average Difference
Approach: Use prefix sum to calculate the left and right averages for each index, then find the index with the minimum absolute difference.

Time Complexity: O(n) - traverse the array once to calculate the total sum and then again to find the minimum average difference.
Space Complexity: O(1) - only a few variables are used for calculations.
*/

public class LC2256_MinAvgDiffrence {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        // Total Sum
        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
        }

        long LS = 0;
        long RS = 0;

        long result = Long.MAX_VALUE;
        int idx = -1;

        for (int i = 0; i < n; i++) {
            LS += nums[i]; // nikalte chalenge
            RS = sum - LS; // LS+RS = sum

            int n1 = i + 1;
            int n2 = n - n1; // n1+n2 = n

            long left_avg = LS / n1;
            long right_avg = (i == n - 1) ? 0 : RS / n2;

            long diff = Math.abs(left_avg - right_avg);

            if (result > diff) {
                result = diff;
                idx = i;
            }
        }
        return (int) idx;
    }

    public static void main(String[] args) {
        LC2256_MinAvgDiffrence obj = new LC2256_MinAvgDiffrence();
        int[] nums = { 2, 5, 3, 9, 5, 3 };
        int result = obj.minimumAverageDifference(nums);
        System.out.println("Index with minimum average difference: " + result);
    }
}
