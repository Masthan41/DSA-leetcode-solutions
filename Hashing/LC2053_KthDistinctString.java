/*
LeetCode 2053 - Kth Distinct String in an Array
Approach: Use a hash map to count the occurrences of each string in the array. Then iterate through the array again and check for strings that have a count of 1 (distinct strings). Decrement k for each distinct string found, and when k reaches 0, return that string. If no such string is found, return an empty string.

Time Complexity: O(n) where n is the length of the array
Space Complexity: O(n) for the hash map
*/

import java.util.*;

class LC2053_KthDistinctString {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        Map<String, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        for (int i = 0; i < n; i++) {
            if (map.get(arr[i]) == 1) {
                k--;
                if (k == 0) {
                    return arr[i];
                }
            }
        }
        return "";
    }

    public static void main(String[] args) {
        LC2053_KthDistinctString solution = new LC2053_KthDistinctString();
        String[] arr = { "d", "b", "c", "b", "c", "a" };
        int k = 2;
        String result = solution.kthDistinct(arr, k);
        System.out.println(result); // Output: "a"
    }
}
