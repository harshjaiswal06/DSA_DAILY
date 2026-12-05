/*
Problem: Middle of Three
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/middle-of-three2926/1

Approach:
Find the minimum and maximum among the three numbers.

Subtract the minimum and maximum from their total sum.
The remaining value is the middle number.

Time Complexity: O(1)
Space Complexity: O(1)
*/

class Solution {
    int middle(int a, int b, int c) {
        // code here

        int min=Math.min(a,Math.min(b,c));

        int max=Math.max(a,Math.max(b,c));

        return a+b+c-max-min;

    }
}