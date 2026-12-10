import java.util.*;

class LC2295_ReplaceElements {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = operations.length;
        int m = nums.length;

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int j = 0; j < m; j++) {
            map.put(nums[j], j);
        }

        for (int i = 0; i < n; i++) {
            int x = operations[i][0];
            int y = operations[i][1];

            int idx = map.get(x);
            nums[idx] = y;
            map.put(y, idx);
        }
        return nums;
    }

    public static void main(String[] a) {
        LC2295_ReplaceElements solution = new LC2295_ReplaceElements();
        int[] nums = { 1, 2, 4, 6 };
        int[][] operations = { { 1, 3 }, { 4, 7 }, { 6, 1 } };
        int[] result = solution.arrayChange(nums, operations);
        System.out.println(Arrays.toString(result)); // Output: [3, 2, 7, 1]
    }
}