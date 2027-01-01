/*
Problem: 2529. Maximum Count of Positive Integer and Negative Integer
Platform: LeetCode
Problem Link: https://leetcode.com/problems/maximum-count-of-positive-integer-and-negative-integer/

Approach:
Traverse the sorted array until the first positive number.
Count negative numbers in h and zeroes in g.
Calculate the positive count using the array length.
Return the maximum of positive and negative counts.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public int maximumCount(int[] nums) {
        int h = 0;
        int g = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) {
                break;
            }

            if (nums[i] != 0) {
                h++;
            }

            if (nums[i] == 0) {
                g++;
            }
        }

        return Math.max(h, nums.length - h - g);
    }
}