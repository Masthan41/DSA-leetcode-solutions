/*
LeetCode 3983 - Subsequence after one replacement
Approach: Use a two-pointer technique to find the first and last indices in t that can be matched with s. Then check if there exists an index in s such that the left part of s can match with the left part of t and the right part of s can match with the right part of t after one replacement.
Time Complexity: O(n + m) where n and m are the lengths of s and t respectively.
Space Complexity: O(n) for the leftFirstFreeIdx and rightFirstFreeIdx arrays.
*/

import java.util.*;

class LC3983_makeSubsequence {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] leftFirstFreeIdx = new int[n];
        Arrays.fill(leftFirstFreeIdx, 100001);
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i))
                j++;

            if (j == m)
                break;

            leftFirstFreeIdx[i] = j + 1;
            j++;
        }

        int[] rightFirstFreeIdx = new int[n];
        Arrays.fill(rightFirstFreeIdx, -1);
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i))
                j--;

            if (j < 0)
                break;

            rightFirstFreeIdx[i] = j - 1;
            j--;
        }

        for (int i = 0; i < n; i++) {
            int leftFree = (i - 1 >= 0) ? leftFirstFreeIdx[i - 1] : 0;
            int rightFree = (i + 1 < n) ? rightFirstFreeIdx[i + 1] : m - 1;

            if (leftFree <= rightFree)
                return true;
        }
        return false;
    }

    public static void main(String[] a) {
        LC3983_makeSubsequence solution = new LC3983_makeSubsequence();
        System.out.println(solution.canMakeSubsequence("abc", "aabbcc")); // true
        System.out.println(solution.canMakeSubsequence("abc", "def")); // false
        System.out.println(solution.canMakeSubsequence("abc", "abdc")); // true
    }
}