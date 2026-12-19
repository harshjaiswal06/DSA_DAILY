/*
Problem: Palindrome String
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/palindrome-string0817/1

Approach:
Use two pointers, one at the beginning and one at the end.
Compare characters while moving both pointers towards the center.
If any characters differ, return false. Otherwise, return true.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    boolean isPalindrome(String s) {
        // code here

        int low = 0;
        int high = s.length() - 1;

        while (low < high) {

            if (s.charAt(low) != s.charAt(high)) {
                return false;
            }

            low++;
            high--;
        }

        return true;
    }
}