/*
Problem: Print Alternate Elements of an Array
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/print-alternate-elements-of-an-array/1

Approach:
Traverse the array by increasing the index by 2.
Add every element at an even index to the ArrayList.
Return the ArrayList.

Time Complexity: O(n)
Space Complexity: O(n)
*/

import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> getAlternates(int arr[]) {
        ArrayList<Integer> a = new ArrayList<>();

        for (int i = 0; i < arr.length; i += 2) {
            a.add(arr[i]);
        }

        return a;
    }
}