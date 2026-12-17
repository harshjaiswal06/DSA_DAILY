/*
Problem: Find Kth Digit
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/print-the-kth-digit3520/1

Approach:
Calculate a raised to the power b, then extract digits from right to left until reaching the kth digit.

Time Complexity: O(log(a^b))
Space Complexity: O(1)
*/

class Solution {
    static long kthDigit(int a, int b, int k) {
        // code here

        long y = (long) Math.pow(a, b);

        long l = 0;

        while (y > 0) {

            k--;

            if (k == 0) {
                l = y % 10;
            }

            y = y / 10;
        }

        return l;
    }
}