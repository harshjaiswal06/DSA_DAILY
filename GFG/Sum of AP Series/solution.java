/*
Problem: Sum of AP Series
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/sum-of-ap-series4512/1

Approach:
Iterate from 1 to n and add each term of the arithmetic progression.
The nth term is calculated using a + (p - 1) * d.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public int sumOfAP(int n, int a, int d) {
        // code here

        // a + (n - 1)d

        int p = 1;
        int sum = 0;

        while (p <= n) {

            sum += a + (p - 1) * d;

            p++;
        }

        return sum;
    }
}