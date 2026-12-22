/*
LeetCode 3545 - Minimum Deletions for At Most K Distinct Characters
Approach: Use a HashMap to count the occurrences of each character in the string. Store the counts in a list and sort it. If the number of distinct characters is less than or equal to k, return 0. Otherwise, calculate the minimum deletions required by summing the counts of the least frequent characters until only k distinct characters remain.

Time Complexity: O(n * log(n)) where n is the length of the string
Space Complexity: O(n) for the HashMap and ArrayList used to track occurrences and character counts
*/

import java.util.*;

class LC3545_MinDeletions {
    public int minDeletion(String s, int k) {
        int n = s.length();
        Map<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }
        List<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);

        int distinct = map.size();
        if (distinct <= k) {
            return 0;
        }

        int deletions = 0;

        for (int i = 0; i < (distinct - k); i++) {
            deletions += list.get(i);
        }
        return deletions;
    }

    public static void main(String[] args) {
        LC3545_MinDeletions solution = new LC3545_MinDeletions();
        String s = "aaabbbcc";
        int k = 2;
        int result = solution.minDeletion(s, k);
        System.out.println("Minimum deletions required: " + result);
    }
}