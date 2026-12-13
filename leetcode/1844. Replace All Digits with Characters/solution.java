/*
Problem: 1844. Replace All Digits with Characters
Platform: LeetCode
Problem Link: https://leetcode.com/problems/replace-all-digits-with-characters/

Approach:
Traverse the string in pairs.
Keep the character at the even index and replace the
following digit with a character by adding its numeric
value to the previous character.

If the string length is odd, append the last character.

Time Complexity: O(n²) due to string concatenation
Space Complexity: O(n)
*/

class Solution {
    public String replaceDigits(String s) {

        String ans = "";

        for (int i = 0; i < s.length() - 1; i += 2) {

            char a = (char) (s.charAt(i) + (s.charAt(i + 1) - '0'));

            ans += s.charAt(i);
            ans += a;
        }

        if (s.length() % 2 != 0) {
            return ans += s.charAt(s.length() - 1);
        }

        return ans;
    }
}