/*
Problem: 2418. Sort the People
Platform: LeetCode
Problem Link: https://leetcode.com/problems/sort-the-people/

Approach:
Copy the heights array to preserve the original order.
Sort the heights in ascending order.
For each sorted height, find the corresponding person's name.
Store the names in reverse order to get descending height order.

Time Complexity: O(n^2 + n log n)
Space Complexity: O(n)
*/

import java.util.Arrays;

class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int[] nheight = new int[names.length];

        for (int i = 0; i < names.length; i++) {
            nheight[i] = heights[i];
        }

        Arrays.sort(heights);

        String[] arr = new String[heights.length];

        for (int i = 0; i < heights.length; i++) {
            int hj = -1;

            for (int j = 0; j < nheight.length; j++) {
                if (heights[i] == nheight[j]) {
                    hj = j;
                    break;
                }
            }

            arr[i] = names[hj];
        }

        String[] ar = new String[heights.length];
        int p = 0;

        for (int i = heights.length - 1; i >= 0; i--) {
            ar[p] = arr[i];
            p++;
        }

        return ar;
    }
}