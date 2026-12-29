/*
Problem: Count Type of Characters
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/count-type-of-characters3635/1

Approach:
Traverse the string and classify each character into four categories:
1. Uppercase letters
2. Lowercase letters
3. Numeric digits
4. Special characters

Store the counts in an integer array in the required order
and return the array.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public int[] count(String s) {
        int l = 0;
        int u = 0;
        int sd = 0;
        int n = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) >= 65 && s.charAt(i) <= 90) {
                u++;
            } else if (s.charAt(i) >= 97 && s.charAt(i) <= 122) {
                l++;
            } else if (s.charAt(i) >= 48 && s.charAt(i) <= 57) {
                n++;
            } else {
                sd++;
            }
        }

        int[] arr = {u, l, n, sd};

        return arr;
    }
}