/*
Problem: For-Each Loop
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/for-each-loop/1?selectedLang=java

Approach:
Use an enhanced for loop to traverse the array.
Print each element on a separate line.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public void printElements(int[] arr) {
        for (int x : arr) {
            System.out.println(x);
        }
    }
}