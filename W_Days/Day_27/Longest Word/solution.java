/*
Problem: Longest Word
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/display-longest-name0853/1

Approach:
Traverse the array and keep track of the index of the longest string.
Update the index whenever a longer string is found.
Return the string at the maximum index.
If two strings have the same length, the first one is retained.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public String longest(String[] arr) {
        int maxinx = 0;

        for (int i = 1; i < arr.length; i++) {
            String curr = arr[maxinx];
            String cubb = arr[i];

            if (curr.length() >= cubb.length()) {
                maxinx = maxinx;
            } else {
                maxinx = i;
            }
        }

        return arr[maxinx];
    }
}