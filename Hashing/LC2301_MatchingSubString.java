
/*
LeetCode 2301 - Match Substring After Replacement
Approach: Use a HashMap to store the mappings of characters. For each substring of length equal to 'sub' in 's', check if it can be transformed into 'sub' using the mappings. If a character in 'sub' does not match the corresponding character in the substring and there is no valid mapping, then that substring cannot be transformed into 'sub'. If we find a valid transformation for any substring, return true.
Time Complexity: O(n) as we are iterating through the string 's' and checking each substring of length equal to 'sub'.
Space Complexity: O(n) as we are using a HashMap to store the mappings of characters.
*/

import java.util.*;

class LC2301_MatchingSubString {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m = s.length();
        int n = sub.length();

        Map<Character, Set<Character>> mp = new HashMap<>();
        for (char[] mapping : mappings) {
            char from = mapping[0];
            char to = mapping[1];

            mp.computeIfAbsent(from, k -> new HashSet<>()).add(to);
        }

        for (int i = 0; i <= m - n; i++) {
            boolean found = true;

            for (int j = 0; j < n; j++) {
                char c1 = sub.charAt(j);
                char c2 = s.charAt(i + j);

                if (c1 != c2 && !mp.getOrDefault(c1, Collections.emptySet()).contains(c2)) {
                    found = false;
                    break;
                }
            }

            if (found)
                return true;
        }
        return false;
    }

    public static void main(String[] a) {
        LC2301_MatchingSubString solution = new LC2301_MatchingSubString();
        String s = "fool3e7bar";
        String sub = "leet";
        char[][] mappings = { { 'e', '3' }, { 't', '7' }, { 'l', '1' } };
        System.out.println(solution.matchReplacement(s, sub, mappings));
    }
}