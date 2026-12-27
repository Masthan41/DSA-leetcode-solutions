/* LeetCode 3842 - Toggle Light Bulbs
Approach: Use an array to count the occurrences of each bulb number. If a bulb number appears an odd number of times, it will be toggled on, otherwise it will be off. Iterate through the array and collect all bulb numbers that have an odd count.

Time Complexity: O(n) where n is the number of bulbs in the input list
Space Complexity: O(m) where m is the range of bulb numbers (in this case, 101 for bulb numbers 0-100)
*/

import java.util.*;

class LC3842_ToggleLightBulbs {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        int arr[] = new int[101];
        for (int i = 0; i < n; i++) {
            arr[bulbs.get(i)]++;
        }

        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < 101; i++) {
            if (arr[i] % 2 == 1) {
                res.add(i);
            }
        }
        return res;
    }

    public static void main(String[] args) {
        LC3842_ToggleLightBulbs sol = new LC3842_ToggleLightBulbs();
        List<Integer> bulbs = List.of(1, 2, 3, 2, 1, 4);
        List<Integer> result = sol.toggleLightBulbs(bulbs);
        System.out.println(result); // Output: [3, 4]
    }
}
