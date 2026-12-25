/*
Problem: 2574. Left and Right Sum Differences
Platform: LeetCode
Problem Link: https://leetcode.com/problems/left-and-right-sum-differences/

Approach:
Create two arrays to store the left and right sums for each index.
Calculate the prefix sum from left to right and the suffix sum
from right to left.
Find the absolute difference between both sums at every index.
Return the modified leftarr.

Time Complexity: O(n)
Space Complexity: O(n)
*/

class Solution {
    public int[] leftRightDifference(int[] nums) {
        int[] leftarr = new int[nums.length];

        int[] rightarr = new int[nums.length];

        leftarr[0] = 0;
        rightarr[nums.length - 1] = 0;

        int prev = 0;
        int rprev = 0;

        for (int i = 1; i < nums.length; i++) {
            leftarr[i] = nums[i - 1] + prev;
            prev = nums[i - 1] + prev;
        }

        for (int i = nums.length - 2; i >= 0; i--) {
            rightarr[i] = nums[i + 1] + rprev;
            rprev = nums[i + 1] + rprev;
        }

        for (int i = 0; i < nums.length; i++) {
            leftarr[i] = Math.abs(leftarr[i] - rightarr[i]);
        }

        return leftarr;
    }
}