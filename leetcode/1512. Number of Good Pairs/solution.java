/*
Problem: 1512. Number of Good Pairs
Platform: LeetCode
Problem Link: https://leetcode.com/problems/number-of-good-pairs/

Approach:
Use two nested loops to check every pair of indices.
If nums[i] == nums[j] and i < j, increment the count.

Time Complexity: O(n^2)
Space Complexity: O(1)
*/

class Solution {
    public int numIdenticalPairs(int[] nums) {

        int count = 0;

        for (int i = 0; i < nums.length - 1; i++) {

            int curr = nums[i];

            for (int j = i + 1; j < nums.length; j++) {

                if (curr == nums[j]) {
                    count++;
                }
            }
        }

        return count;
    }
}