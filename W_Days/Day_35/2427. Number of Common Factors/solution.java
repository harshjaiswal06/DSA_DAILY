/*
Problem: 2427. Number of Common Factors
Platform: LeetCode
Problem Link: https://leetcode.com/problems/number-of-common-factors/

Approach:
Find the minimum of a and b.
Check every integer from 2 to the minimum.
If a number divides both a and b, increment the count.
Initialize count to 1 to include the common factor 1.

Time Complexity: O(min(a, b))
Space Complexity: O(1)
*/

class Solution {
    public int commonFactors(int a, int b) {
        int m = Math.min(a, b);

        int count = 1;

        for (int i = 2; i <= m; i++) {
            if (a % i == 0 && b % i == 0) {
                count++;
            }
        }

        return count;
    }
}