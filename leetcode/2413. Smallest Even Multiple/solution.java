/*
Problem: 2413. Smallest Even Multiple
Platform: LeetCode
Problem Link: https://leetcode.com/problems/smallest-even-multiple/

Approach:
Iterate from 1 to 1500 and find the first number
that is divisible by both 2 and n.

Time Complexity: O(1) - bounded loop
Space Complexity: O(1)
*/

class Solution {
    public int smallestEvenMultiple(int n) {

        for (int i = 1; i <= 1500; i++) {

            if (i % 2 == 0 && i % n == 0) {
                return i;
            }
        }

        return -1;
    }
}