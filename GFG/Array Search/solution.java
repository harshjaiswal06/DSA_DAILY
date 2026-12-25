/*
Problem: Array Search
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/search-an-element-in-an-array-1587115621/1

Approach:
Traverse the array and compare each element with x.
If a match is found, return its index.
If no match is found, return -1.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public int search(int arr[], int x) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                return i;
            }
        }

        return -1;
    }
}