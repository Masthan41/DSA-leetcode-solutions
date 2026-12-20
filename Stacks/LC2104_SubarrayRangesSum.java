/*
LeetCode 2104 - Sum of Subarray Ranges
Approach: Use a stack to find the next greater and smaller elements for each element in the array. For each element, calculate the number of subarrays where it is the maximum and minimum, and use these counts to compute the total contribution of that element to the sum of subarray ranges.  

(same logic of leetcode 907 - Sum of Subarray Minimums and leetcode 2104 - Sum of Subarray Ranges)

Time complexity: O(n) as we are iterating through the array multiple times but each element is pushed and popped from the stack at most once.
Space complexity: O(n) as we are using stacks to keep track of the indices of elements in the array.
*/

import java.util.Stack;

class LC2104_SubarrayRangesSum {
    public long subArrayMaximus(int nums[]) {
        int n = nums.length;
        Stack<Integer> s = new Stack<>();

        int NGL[] = new int[n];
        for (int i = 0; i < n; i++) {
            while (!s.isEmpty() && nums[s.peek()] < nums[i]) {
                s.pop();
            }
            NGL[i] = s.isEmpty() ? -1 : s.peek();
            s.push(i);
        }
        s.clear();

        int NGR[] = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            while (!s.isEmpty() && nums[s.peek()] <= nums[i]) {
                s.pop();
            }
            NGR[i] = s.isEmpty() ? n : s.peek();
            s.push(i);
        }

        long ans = 0;
        for (int i = 0; i < n; i++) {
            long leftPoints = i - NGL[i];
            long rightPoints = NGR[i] - i;

            ans += (leftPoints * rightPoints) * nums[i];
        }
        return ans;
    }

    public long subArrayMinimums(int nums[]) {
        int n = nums.length;
        Stack<Integer> s = new Stack<>();

        int NSL[] = new int[n];
        for (int i = 0; i < n; i++) {
            while (!s.isEmpty() && nums[s.peek()] > nums[i]) {
                s.pop();
            }
            NSL[i] = s.isEmpty() ? -1 : s.peek();
            s.push(i);
        }
        s.clear();

        int NSR[] = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            while (!s.isEmpty() && nums[s.peek()] >= nums[i]) {
                s.pop();
            }
            NSR[i] = s.isEmpty() ? n : s.peek();
            s.push(i);
        }

        long ans = 0;
        for (int i = 0; i < n; i++) {
            long leftPoints = i - NSL[i];
            long rightPoints = NSR[i] - i;

            ans += (leftPoints * rightPoints) * nums[i];
        }
        return ans;
    }

    public long subArrayRanges(int[] nums) {
        return subArrayMaximus(nums) - subArrayMinimums(nums);
    }

    public static void main(String[] args) {
        LC2104_SubarrayRangesSum obj = new LC2104_SubarrayRangesSum();

        // test case 1
        int nums[] = { 1, 2, 3 };
        System.out.println(obj.subArrayRanges(nums));

        // test case 2
        int nums2[] = { 1, 3, 3 };
        System.out.println(obj.subArrayRanges(nums2));

        // test case 3
        int nums3[] = { 4, -2, -3, 4, 1 };
        System.out.println(obj.subArrayRanges(nums3));

        // test case 4
        int nums4[] = { 1, 2, 3, 4 };
        System.out.println(obj.subArrayRanges(nums4));
    }
}
