/*
LeetCode 3964 - Minimum Lights to Illuminate a Road
Approach: We can use a greedy approach to solve this problem. We will iterate through the lights array and keep track of the cumulative sum of the range updates using a difference array. If at any index the cumulative sum is zero, it means that position is not illuminated, and we need to place a light there. We will then update the difference array to reflect the illumination range of the newly placed light.

Time Complexity: O(n) where n is the length of the lights array. We traverse the array twice: once to apply the range updates and once to check for unilluminated positions.
Space Complexity: O(n) as we are using an additional array of size n to store the difference values.
*/

class LC3964_MinLights {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n];

        // Apply range updates using the lights array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int L = Math.max(0, i - lights[i]);
                int R = Math.min(n - 1, i + lights[i]);

                diff[L] += 1;
                if (R + 1 < n)
                    diff[R + 1] -= 1;
            }
        }

        int cumSum = 0;
        int result = 0;

        for (int i = 0; i < n; i++) {
            cumSum += diff[i];

            if (cumSum == 0) {
                result++;

                cumSum += 1;

                int R = Math.min(n - 1, i + 2);

                if (R + 1 < n) {
                    diff[R + 1] -= 1;
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        LC3964_MinLights solution = new LC3964_MinLights();
        int[] lights = { 0, 0, 0, 0, 0 };
        int result = solution.minLights(lights);
        System.out.println("Minimum number of lights needed: " + result);
    }
}
