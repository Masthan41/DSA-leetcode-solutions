/*
LeetCode 672 - Bulb Switcher II
Approach: Use a BFS approach to simulate the flipping of bulbs with different buttons.
Time Complexity: O(4^presses * n) where n is the number of bulbs and presses is the number of button presses
Space Complexity: O(4^presses) for storing the visited states
*/

import java.util.*;

class LC672_BulbSwitcherII {
    public int flipLights(int n, int presses) {

        n = Math.min(n, 6);

        Set<Integer> visited = new HashSet<>();
        Queue<int[]> queue = new LinkedList<>();

        int initial = (1 << n) - 1;

        queue.offer(new int[] { initial, 0 });
        visited.add(initial);

        while (!queue.isEmpty()) {

            int[] curr = queue.poll();

            int state = curr[0];
            int count = curr[1];

            if (count == presses) {
                continue;
            }

            for (int button = 0; button < 4; button++) {

                int mask = 0;

                for (int i = 0; i < n; i++) {

                    boolean flip = false;

                    if (button == 0)
                        flip = true;
                    if (button == 1 && (i + 1) % 2 == 0)
                        flip = true;
                    if (button == 2 && (i + 1) % 2 == 1)
                        flip = true;
                    if (button == 3 && (i + 1) % 3 == 1)
                        flip = true;

                    if (flip) {
                        mask |= (1 << i);
                    }
                }

                int next = state ^ mask;

                if (visited.add(next)) {
                    queue.offer(new int[] { next, count + 1 });
                }
            }
        }
        Set<Integer> current = new HashSet<>();
        current.add(initial);

        for (int i = 0; i < presses; i++) {
            Set<Integer> nextStates = new HashSet<>();

            for (int state : current) {
                for (int button = 0; button < 4; button++) {
                    int mask = 0;

                    for (int j = 0; j < n; j++) {
                        boolean flip = switch (button) {
                            case 0 -> true;
                            case 1 -> (j + 1) % 2 == 0;
                            case 2 -> (j + 1) % 2 == 1;
                            default -> (j + 1) % 3 == 1;
                        };

                        if (flip)
                            mask |= (1 << j);
                    }

                    nextStates.add(state ^ mask);
                }
            }

            current = nextStates;
        }
        return current.size();
    }

    public static void main(String[] args) {
        LC672_BulbSwitcherII solution = new LC672_BulbSwitcherII();
        int n = 3; // Number of bulbs
        int presses = 1; // Number of button presses
        int result = solution.flipLights(n, presses);
        System.out.println("Number of different states: " + result);
    }
}