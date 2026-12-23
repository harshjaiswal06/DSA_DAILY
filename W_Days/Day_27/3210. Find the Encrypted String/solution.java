/*
Problem: 3210. Find the Encrypted String
Platform: LeetCode
Problem Link: https://leetcode.com/problems/find-the-encrypted-string/

Approach:
Traverse the string and shift each character by k positions.
If the index goes beyond the string length, wrap around using
the remaining position.
Build and return the encrypted string.

Time Complexity: O(n^2) due to String concatenation
Space Complexity: O(n)
*/

class Solution {
    public String getEncryptedString(String s, int k) {
        String ans = "";

        for (int i = 0; i < s.length(); i++) {
            if (i + k >= s.length()) {
                int p = (i + k) - s.length();

                while (p >= s.length()) {
                    p -= s.length();
                }

                ans += s.charAt(p);
            } else {
                ans += s.charAt(i + k);
            }
        }

        return ans;
    }
}