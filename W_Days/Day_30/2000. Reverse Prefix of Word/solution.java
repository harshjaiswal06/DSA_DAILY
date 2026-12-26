/*
Problem: 2000. Reverse Prefix of Word
Platform: LeetCode
Problem Link: https://leetcode.com/problems/reverse-prefix-of-word/

Approach:
Find the first occurrence of character ch in the word.
If found, reverse the substring from index 0 to that position.
Append the remaining characters without changing their order.
If ch is not found, return the original word.

Time Complexity: O(n^2) due to String concatenation
Space Complexity: O(n)
*/

class Solution {
    public String reversePrefix(String word, char ch) {
        int flag = 0;

        int idx = -1;

        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == ch) {
                flag = 1;
                idx = i;
                break;
            }
        }

        String ans = "";

        if (flag == 1) {
            for (int i = idx; i >= 0; i--) {
                ans += word.charAt(i);
            }

            for (int i = idx + 1; i < word.length(); i++) {
                ans += word.charAt(i);
            }

            return ans;
        } else {
            return word;
        }
    }
}