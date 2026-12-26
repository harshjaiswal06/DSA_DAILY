/*
Problem: Cyclically Rotate an Array by One
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/cyclically-rotate-an-array-by-one2614/1

Approach:
Store the last element of the array.
Traverse the array from left to right, shifting each element
one position to the right.
Place the stored last element at the first position.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public void rotate(int[] arr) {
        int n = arr[arr.length - 1];

        int prev = n;

        for (int i = 1; i < arr.length; i++) {
            int temp = arr[i - 1];
            arr[i - 1] = prev;
            prev = temp;
        }

        arr[arr.length - 1] = prev;
    }
}