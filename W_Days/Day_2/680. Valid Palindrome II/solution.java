/*
Problem: 680. Valid Palindrome II
Platform: LeetCode
Problem Link: https://leetcode.com/problems/valid-palindrome-ii/

Approach:
Use two pointers, left and right, starting from both ends of the string.

If the characters match, move both pointers inward.
If a mismatch occurs, try skipping either the left character or the right character.

Check whether the remaining substring is a palindrome in both cases.
If either option results in a palindrome, return true.
Otherwise, return false.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public boolean validPalindrome(String s) {

        int left = 0;
        int right = s.length() - 1;
        int p = 1;

        while (left < right) {

            if (s.charAt(left) != s.charAt(right) && p > 0) {

                boolean valid = true;

                if (s.charAt(left + 1) == s.charAt(right)) {

                    int pleft = left + 1;
                    int rright = right;

                    while (pleft < rright) {

                        if (s.charAt(pleft) != s.charAt(rright)) {
                            valid = false;
                            break;
                        }

                        pleft++;
                        rright--;
                    }

                    if (valid) {
                        return true;
                    }
                }

                valid = true;

                if (s.charAt(left) == s.charAt(right - 1)) {

                    int pleft = left;
                    int rright = right - 1;

                    while (pleft < rright) {

                        if (s.charAt(pleft) != s.charAt(rright)) {
                            valid = false;
                            break;
                        }

                        pleft++;
                        rright--;
                    }

                    if (valid) {
                        return true;
                    }
                }

                return false;
            }

            else if (s.charAt(left) != s.charAt(right) && p == 0) {
                return false;
            }

            else {
                left++;
                right--;
            }
        }

        return true;
    }
}