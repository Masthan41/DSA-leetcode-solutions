/*
LeetCode 1201 - Ugly Number III
Approach: First find the GCD and LCM of the given numbers a, b, c. Then use binary search to find the nth ugly number. The count function counts how many ugly numbers are there less than or equal to x using the inclusion-exclusion principle.

Time Complexity: O(log(max(a, b, c) * n)) as we are performing binary search on the range of numbers and for each mid value, we are counting the number of ugly numbers less than or equal to mid.
Space Complexity: O(1) as we are using only a few variables to store the GCD and LCM values.
*/

class LC1201_UglyNumberIII {
    private long ab, bc, ac, abc;

    private long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }

    private long count(long x, long a, long b, long c) {
        long cnt = x / a + x / b + x / c;
        cnt -= x / ab;
        cnt -= x / bc;
        cnt -= x / ac;
        cnt += x / abc;
        return cnt;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        ab = lcm(a, b);
        bc = lcm(b, c);
        ac = lcm(a, c);
        abc = lcm(ab, c);

        long l = 1, r = 2_000_000_000L, result = r;

        while (l <= r) {
            long mid = l + (r - l) / 2;

            if (count(mid, a, b, c) >= n) {
                result = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return (int) result;
    }

    public static void main(String a[]) {
        LC1201_UglyNumberIII obj = new LC1201_UglyNumberIII();
        System.out.println(obj.nthUglyNumber(3, 2, 3, 5));
        System.out.println(obj.nthUglyNumber(4, 2, 3, 4));
        System.out.println(obj.nthUglyNumber(5, 2, 11, 13));
        System.out.println(obj.nthUglyNumber(1000000000, 2, 217983653, 336916467));
    }
}