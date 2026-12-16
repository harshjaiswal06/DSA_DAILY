/*
Problem: Array or List Traversal
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/array-traversal/1

Approach:
Use an enhanced for loop to traverse the array and print each element followed by a space.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public void arrayTraversal(int[] arr) {
        // code here
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}