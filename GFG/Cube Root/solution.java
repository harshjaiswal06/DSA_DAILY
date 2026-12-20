/*
Problem: Cube Root
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/cube-root-of-a-number0915/1

Approach:
Start from 1 and increment i until its cube is greater than or equal to n.
If the cube equals n, return i.
Otherwise, return i - 1 to get the floor of the cube root.

Time Complexity: O(∛n)
Space Complexity: O(1)
*/

class Solution {
    public int cubeRoot(int n) {
        long i = 1;

        while (i * i * i < n) {
            i++;
        }

        if (i * i * i == n) {
            return (int) i;
        }

        return (int) (i - 1);
    }
}