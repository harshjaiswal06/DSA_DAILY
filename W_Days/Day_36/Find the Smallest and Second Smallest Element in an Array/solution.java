/*
Problem: Find the Smallest and Second Smallest Element in an Array
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/find-the-smallest-and-second-smallest-element-in-an-array3226/1

Approach:
Traverse the array and maintain two variables:
f stores the smallest element.
s stores the second smallest distinct element.
Update both values whenever a smaller element is found.
If a second smallest element does not exist, return -1.

Time Complexity: O(n)
Space Complexity: O(1) auxiliary space
*/

import java.util.*;

class Solution {
    public ArrayList<Integer> minAnd2ndMin(int[] arr) {
        ArrayList<Integer> rr = new ArrayList<>();

        int f = Integer.MAX_VALUE;
        int s = Integer.MAX_VALUE;

        for (int x : arr) {
            if (x < f) {
                int p = f;
                f = x;
                s = p;
            } else if (x < s && x != f) {
                s = x;
            }
        }

        if (f == Integer.MAX_VALUE || s == Integer.MAX_VALUE) {
            return new ArrayList<>(Arrays.asList(-1));
        }

        rr.add(f);
        rr.add(s);

        return rr;
    }
}