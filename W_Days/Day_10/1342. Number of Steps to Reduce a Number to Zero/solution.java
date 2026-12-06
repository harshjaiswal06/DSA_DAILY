/*
Problem: 1342. Number of Steps to Reduce a Number to Zero
Platform: LeetCode
Problem Link: https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/

Approach:
If the number is odd, subtract 1.
If the number is even, divide it by 2.
Repeat until the number becomes 0.

Time Complexity: O(log n)
Space Complexity: O(1)
*/

class Solution {
    public int numberOfSteps(int num) {

        int count = 0;

        while (num != 0) {

            if (num % 2 != 0) {
                num = num - 1;
            }
            else {
                num = num / 2;
            }

            count++;
        }
        return count;
    }
}