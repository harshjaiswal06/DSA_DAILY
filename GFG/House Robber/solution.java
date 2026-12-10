/*
Problem: House Robber
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/house-robber/1

Approach:
To maximize the money, rob alternate houses.
If n is even, rob n/2 houses.
If n is odd, rob (n/2)+1 houses.

Time Complexity: O(1)
Space Complexity: O(1)
*/

class Solution {
    public int maximizeMoney(int n, int k) {
        // code here

        if (n % 2 == 0) {
            return k * (n / 2);
        }

        return k * ((n / 2) + 1);
    }
}