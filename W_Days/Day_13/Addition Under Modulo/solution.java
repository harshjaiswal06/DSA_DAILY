/*
Problem: Addition Under Modulo
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/sum-under-modulo/1

Approach:
Add a and b, then take the modulo M to get the result.

Time Complexity: O(1)
Space Complexity: O(1)
*/

class Solution {
    public int sumUnderModulo(int a, int b, int M) {
        // code here

        return ((a + b) % M);
    }
}