/*
Problem: 1678. Goal Parser Interpretation
Platform: LeetCode
Problem Link: https://leetcode.com/problems/goal-parser-interpretation/

Approach:
Traverse the command string.
- Replace 'G' with "G".
- Replace "(al)" with "al".
- Replace "()" with "o".

Time Complexity: O(n)
Space Complexity: O(n)
*/

class Solution {
    public String interpret(String command) {

        String ans = "";

        for (int i = 0; i < command.length();) {

            if (command.charAt(i) == 'G') {
                ans += "G";
                i++;
            } else if (command.charAt(i) == '(' && command.charAt(i + 1) == 'a') {
                i += 4;
                ans += "al";
            } else {
                ans += "o";
                i += 2;
            }
        }

        return ans;
    }
}