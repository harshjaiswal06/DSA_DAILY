/*
Problem: 2828. Check if a String Is an Acronym of Words
Platform: LeetCode
Problem Link: https://leetcode.com/problems/check-if-a-string-is-an-acronym-of-words/

Approach:
Traverse the words list and concatenate the first character of each word.
Compare the resulting string with the given string s.

Time Complexity: O(n + m)
Space Complexity: O(n)
*/

class Solution {
    public boolean isAcronym(List<String> words, String s) {

        String ans = "";

        for (String d : words) {
            ans += d.charAt(0) + "";
        }

        if (ans.equals(s)) {
            return true;
        }
        return false;
    }
}