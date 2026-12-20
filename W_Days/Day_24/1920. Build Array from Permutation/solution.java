/*
Problem: 1920. Build Array from Permutation
Platform: LeetCode
Problem Link: https://leetcode.com/problems/build-array-from-permutation/

Approach:
Create a new array of the same length.
Traverse nums and assign nums[nums[i]] to ans[i].
Return the resulting array.

Time Complexity: O(n)
Space Complexity: O(n)
*/

class Solution {
    public int[] buildArray(int[] nums) {

        int[] ans = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {

            ans[i] = nums[nums[i]];

        }

        return ans;
    }
}