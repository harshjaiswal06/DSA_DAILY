/*
Problem: Absolute Value
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/absolute-value/1

Approach:
If n is negative, return its negation.
Otherwise, return n.
Alternatively, use Math.abs(n).

Time Complexity: O(1)
Space Complexity: O(1)
*/

class Solution {
    public int absolute(int n) {
        // code here

        if (n < 0) {
            return (n * -1);
        }
        return (n * 1);
    }
}