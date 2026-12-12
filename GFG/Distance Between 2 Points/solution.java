/*
Problem: Distance Between 2 Points
Platform: GeeksforGeeks
Problem Link: [Link not verified]

Approach:
Use the Euclidean distance formula:

Distance = √((x2 - x1)² + (y2 - y1)²)

Round the result to the nearest integer.

Time Complexity: O(1)
Space Complexity: O(1)
*/

class Solution {
    public int distance(int x1, int y1, int x2, int y2) {
        // code here

        double x3 = x2 - x1;
        double y3 = y2 - y1;

        x3 = Math.pow(x3, 2);
        y3 = Math.pow(y3, 2);

        return (int) Math.round(Math.sqrt(x3 + y3));
    }
}