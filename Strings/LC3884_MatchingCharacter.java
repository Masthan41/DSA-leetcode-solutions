/*
Leetcode 3884 - First Matching characters from both ends
Approach - Iterate through the string from the start to the middle. For each character at index i, compare it with the character at index n - i - 1 (the corresponding character from the end). If they match, return the index i. If no matching characters are found after checking all pairs, return -1.

Time Complexity - O(n) where n is the length of the string.
Space Complexity - O(1) since we are using a constant amount of space.
*/

//you can use two pointer approach as well, one pointer starting from the beginning and the other from the end, and move them towards each other until they meet or find a match.

class LC3884_MatchingCharacter {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        LC3884_MatchingCharacter solution = new LC3884_MatchingCharacter();
        String s = "abca";
        int index = solution.firstMatchingIndex(s);
        System.out.println("First matching index: " + index); // Output: 0
    }
}
