/*
Problem: 2011. Final Value of Variable After Performing Operations
Platform: LeetCode
Problem Link: https://leetcode.com/problems/final-value-of-variable-after-performing-operations/

Approach:
Check each operation:
- "++X" or "X++" increases the value by 1.
- "--X" or "X--" decreases the value by 1.

Return the final value.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public int finalValueAfterOperations(String[] operations) {

        String s1 = "++X";
        String s2 = "--X";
        String s3 = "X--";
        String s4 = "X++";

        int sum = 0;

        for (int i = 0; i < operations.length; i++) {

            if (operations[i].equals(s1)) {
                sum += 1;
            }
            else if (operations[i].equals(s2)) {
                sum -= 1;
            }
            else if (operations[i].equals(s3)) {
                sum -= 1;
            }
            else if (operations[i].equals(s4)) {
                sum += 1;
            }
        }

        return sum;
    }
}