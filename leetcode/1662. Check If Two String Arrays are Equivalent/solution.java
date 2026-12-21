/*
Problem: 1662. Check If Two String Arrays are Equivalent
Platform: LeetCode
Problem Link: https://leetcode.com/problems/check-if-two-string-arrays-are-equivalent/

Approach:
Concatenate all strings in word1 into compare1 and all strings
in word2 into compare2.
Compare both resulting strings using equals().
Return true if they are equal; otherwise, return false.

Time Complexity: O(n + m + L)
Space Complexity: O(L)
*/

class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        String compare1 = "";
        String compare2 = "";

        for (int i = 0; i < word1.length; i++) {
            compare1 += word1[i];
        }

        for (int i = 0; i < word2.length; i++) {
            compare2 += word2[i];
        }

        if (compare1.equals(compare2)) {
            return true;
        }

        return false;
    }
}