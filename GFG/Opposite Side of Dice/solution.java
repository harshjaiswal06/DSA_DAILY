/*
Problem: Opposite Side of Dice
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/the-dice-problem2316/1

Approach:
The sum of opposite faces of a standard dice is always 7.
Therefore, the opposite face is 7 - n.

Time Complexity: O(1)
Space Complexity: O(1)
*/

class Solution {
    public int oppositeFaceOfDice(int n) {
        // code here

        // Dice has 6 faces:
        /*
        1 + 6 = 7
        2 + 5 = 7
        3 + 4 = 7
        */

        return 7 - n;
    }
}