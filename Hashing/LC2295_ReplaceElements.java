/*
LeetCode 2295 - Replace Elements in an Array
Approach: Use a HashMap to store the index of each element in the array. For each operation, find the index of the element to be replaced using the HashMap, update the array, and update the HashMap with the new value and its index.
Time Complexity: O(n) as we iterate through the operations and perform constant time operations for each.
Space Complexity: O(n) as we use a HashMap to store the indices of the elements in the array.   
*/

import java.util.*;

class LC2295_ReplaceElements {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = operations.length;
        int m = nums.length;

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int j = 0; j < m; j++) {
            map.put(nums[j], j);
        }

        for (int i = 0; i < n; i++) {
            int x = operations[i][0];
            int y = operations[i][1];

            int idx = map.get(x);
            nums[idx] = y;
            map.put(y, idx);
        }
        return nums;
    }

    public static void main(String[] a) {
        LC2295_ReplaceElements solution = new LC2295_ReplaceElements();
        int[] nums = { 1, 2, 4, 6 };
        int[][] operations = { { 1, 3 }, { 4, 7 }, { 6, 1 } };
        int[] result = solution.arrayChange(nums, operations);
        System.out.println(Arrays.toString(result)); // Output: [3, 2, 7, 1]
    }
}