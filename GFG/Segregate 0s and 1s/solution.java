/*
Problem: Segregate 0s and 1s
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/segregate-0s-and-1s5106/1

Approach:
Count the number of 1s in the array.
Calculate the number of 0s.
Fill the first part of the array with 0s and the remaining part with 1s.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    void segregate0and1(int[] arr) {
        int count = 0;

        for (int i : arr) {
            if (i == 1) {
                count++;
            }
        }

        int a = arr.length - count - 1;

        for (int i = 0; i <= a; i++) {
            arr[i] = 0;
        }

        for (int i = a + 1; i < arr.length; i++) {
            arr[i] = 1;
        }
    }
}