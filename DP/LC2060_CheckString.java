/*
LeetCode 2060 - Check if an Original String Exists Given Two Encoded Strings
Approach: Use a recursive approach with memoization to check if two encoded strings can represent the same original string. The function `solve` takes indices of both strings and a difference counter to track the number of unmatched characters. It handles cases for digits and letters in both strings, updating the difference accordingly. Memoization is used to store previously computed results to optimize performance.
Time Complexity: O(n * m * d) where n and m are the lengths of the two strings and d is the range of possible differences (from -999 to 999).
Space Complexity: O(n * m * d) for the memoization array.
*/

import java.util.Arrays;

class LC2060_CheckString {
    int[][][] memo = new int[41][41][1999];

    private boolean solve(int i, int j, int diff, String s1, String s2) {
        // Base case: both strings fully processed
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        // Memoization (offset diff by 999 to avoid negative index)
        if (memo[i][j][diff + 999] != -1) {
            return memo[i][j][diff + 999] == 1;
        }

        // Case: Digits in s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < s1.length() && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (solve(k + 1, j, diff + num, s1, s2)) {
                    memo[i][j][diff + 999] = 1;
                    return true;
                }
            }
        }

        // Case: Digits in s2
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < s2.length() && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (solve(i, k + 1, diff - num, s1, s2)) {
                    memo[i][j][diff + 999] = 1;
                    return true;
                }
            }
        }

        // Case: s1 has extra unmatched characters, consume a letter from s2
        if (diff > 0 && j < s2.length() && Character.isLetter(s2.charAt(j))) {
            if (solve(i, j + 1, diff - 1, s1, s2)) {
                memo[i][j][diff + 999] = 1;
                return true;
            }
        }

        // Case: s2 has extra unmatched characters, consume a letter from s1
        if (diff < 0 && i < s1.length() && Character.isLetter(s1.charAt(i))) {
            if (solve(i + 1, j, diff + 1, s1, s2)) {
                memo[i][j][diff + 999] = 1;
                return true;
            }
        }

        // Case: Both sides balanced, letters must match
        if (diff == 0 && i < s1.length() && j < s2.length() && s1.charAt(i) == s2.charAt(j)) {
            if (solve(i + 1, j + 1, diff, s1, s2)) {
                memo[i][j][diff + 999] = 1;
                return true;
            }
        }

        memo[i][j][diff + 999] = 0;
        return false;
    }

    public boolean possiblyEquals(String s1, String s2) {
        for (int[][] a : memo) {
            for (int[] b : a) {
                Arrays.fill(b, -1);
            }
        }
        return solve(0, 0, 0, s1, s2);
    }

    public static void main(String[] args) {
        LC2060_CheckString solution = new LC2060_CheckString();
        String s1 = "a2b";
        String s2 = "c3";
        boolean result = solution.possiblyEquals(s1, s2);
        System.out.println("The strings can be equal: " + result);
    }
}
