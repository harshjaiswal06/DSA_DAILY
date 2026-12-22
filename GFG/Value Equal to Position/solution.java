/*
Problem: Value Equal to Position
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/value-equal-to-index-value1330/1

Approach:
Traverse the array and check whether each element is equal to its
1-based position (index + 1).
If they are equal, add that position to the ArrayList.
Return the ArrayList containing all matching positions.

Time Complexity: O(n)
Space Complexity: O(k), where k is the number of matching elements.
*/

class Solution {
    public static ArrayList<Integer> valEqualToPos(int[] arr) {
        ArrayList<Integer> a = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            if (i + 1 == arr[i]) {
                a.add(i + 1);
            }
        }

        return a;
    }
}