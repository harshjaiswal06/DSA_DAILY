/*
Problem: Find the Camel
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/find-the-camel3348/1

Approach:
Traverse the string and check each character.
If its ASCII value lies between 65 and 90, it represents
an uppercase English letter.
Increment the count for every uppercase character.
Return the final count.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    int countCamelCase(String s) {
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) >= 65 && s.charAt(i) <= 90) {
                count++;
            }
        }

        return count;
    }
}