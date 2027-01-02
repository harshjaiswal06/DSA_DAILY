/*
Problem: Sum of Numbers or Number
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/sum-of-numbers-or-number1219/1

Approach:
Convert both strings into BigInteger objects.
Add them using the add() method.
Convert the result back into a String.

Time Complexity: O(n + m)
Space Complexity: O(n + m)
*/

import java.math.BigInteger;

class Solution {
    String findSum(String s1, String s2) {
        BigInteger b1 = new BigInteger(s1);
        BigInteger b2 = new BigInteger(s2);

        BigInteger sum = b1.add(b2);

        return sum.toString();
    }
}