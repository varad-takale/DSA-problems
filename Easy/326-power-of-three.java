// 326. Power of Three (Easy)
// https://leetcode.com/problems/power-of-three/
// Runtime: 24 ms  Memory: 45 MB
class Solution {
    public boolean isPowerOfThree(int n) {
        // if (n <= 0) {
        //     return false;
        // }

        // while (n % 3 == 0) {
        //     n = n / 3;
        // }

        // return n == 1;

        return n > 0 && 1162261467 % n == 0;
    }
}
