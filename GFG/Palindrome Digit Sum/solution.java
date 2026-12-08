/*
Problem: Palindrome Digit Sum
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/palindrome-digit-sum/1

Approach:
Calculate the sum of all digits of n.
Extract the last digit of the sum and compare it
with every digit while traversing the sum.
If all digits match, return true; otherwise, return false.

Time Complexity: O(log n)
Space Complexity: O(1)
*/

class Solution {
    boolean isDigitSumPalindrome(int n) {
        int y = n;
        // code here

        int sum = 0;

        while (n > 0) {
            sum += n % 10;
            n = n / 10;
        }

        int l = sum % 10;

        while (sum > 0) {

            if (sum % 10 != l) return false;

            sum = sum / 10;
        }

        return true;
    }
}