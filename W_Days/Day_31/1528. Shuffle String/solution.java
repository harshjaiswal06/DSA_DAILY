/*
Problem: 1528. Shuffle String
Platform: LeetCode
Problem Link: https://leetcode.com/problems/shuffle-string/

Approach:
Create a string array of the same length as indices.
Traverse the indices array and place each character of s
at its correct position in the new array.
Concatenate the characters in order and return the result.

Time Complexity: O(n^2) due to String concatenation
Space Complexity: O(n)
*/

class Solution {
    public String restoreString(String s, int[] indices) {
        String[] arr = new String[indices.length];

        int i = 0;

        for (int c : indices) {
            arr[c] = s.charAt(i) + "";
            i++;
        }

        String ans = "";

        for (String c : arr) {
            ans += c;
        }

        return ans;
    }
}