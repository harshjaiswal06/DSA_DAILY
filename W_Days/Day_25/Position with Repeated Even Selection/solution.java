/*
Problem: Position with Repeated Even Selection
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/finding-position2223/1?source=explore

Approach:
Find the largest power of 2 that is less than or equal to n.
Start with ans = 1 and repeatedly double it while ans * 2 <= n.
Return the resulting value.

Time Complexity: O(log n)
Space Complexity: O(1)
*/

class Solution {
    static long nthPosition(long n) {
        long ans = 1;

        while (ans * 2 <= n) {
            ans *= 2;
        }

        return ans;
    }
}