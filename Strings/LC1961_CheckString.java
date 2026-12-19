/*
LeetCode 1961 - Check If String Is a Prefix of Array
Approach: Iterate through the array of words and concatenate them until the concatenated string matches the input string or exceeds it.

Time Complexity: O(n) where n is the length of the input string s, since we may need to check each character of s against the concatenated words.
Space Complexity: O(1) since we are using a constant amount of extra space for the index variable and loop counters.
*/

class LC1961_CheckString {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int i = 0;

        for (String word : words) {
            for (char ch : word.toCharArray()) {
                if (i < n && s.charAt(i) == ch) {
                    i++;
                } else {
                    return false;
                }
            }
            if (i == n) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        LC1961_CheckString solution = new LC1961_CheckString();
        String s = "iloveleetcode";
        String[] words = { "i", "love", "leetcode", "apples" };
        boolean result = solution.isPrefixString(s, words);
        System.out.println(result); // Output: true
    }
}
