/*
Problem: 2315. Count Asterisks
Platform: LeetCode
Problem Link: https://leetcode.com/problems/count-asterisks/

Approach:
Use a boolean flag to track whether the current position is outside a pair of vertical bars.
Count '*' only when the flag is true.
Toggle the flag whenever a '|' is encountered.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public int countAsterisks(String s) {
        boolean flag = true;

        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            if (flag == true && s.charAt(i) == '*') {
                count++;
            } else if (flag == false && s.charAt(i) == '|') {
                flag = true;
            } else if (flag == true && s.charAt(i) == '|') {
                flag = false;
            }
        }

        return count;
    }
}