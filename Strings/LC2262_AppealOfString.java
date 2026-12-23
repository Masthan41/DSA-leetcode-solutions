/*
Leetcode 2262: Total Appeal of A String
Approach: For each character in the string, calculate its contribution to the total appeal by considering how many substrings it appears in and also keep a track of the last index where each character appeared to avoid double counting.
Time Complexity: O(n) - where n is the length of the string s
Space Complexity: O(1) - we are using a fixed size array of length 26 to store the last index of each character
*/

import java.util.Arrays;

class LC2262_AppealOfString {
    public long appealSum(String s) {
        int n = s.length();
        int lastIdx[] = new int[26];
        Arrays.fill(lastIdx, -1);

        long res = 0;
        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';

            int left = i - lastIdx[ch];
            int right = n - i;

            res += (long) left * right;
            lastIdx[ch] = i;
        }
        return res;
    }

    public static void main(String[] args) {
        LC2262_AppealOfString obj = new LC2262_AppealOfString();
        String s = "abbca";
        long result = obj.appealSum(s);
        System.out.println("The appeal sum of the string \"" + s + "\" is: " + result);
    }
}
