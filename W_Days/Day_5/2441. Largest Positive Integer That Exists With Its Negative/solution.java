/*
Problem: 2441. Largest Positive Integer That Exists With Its Negative
Platform: LeetCode
Problem Link: https://leetcode.com/problems/largest-positive-integer-that-exists-with-its-negative/

Approach:
Sort the array in ascending order.

Traverse the array from right to left to find the largest positive number.
For each positive number, check whether its corresponding negative value
exists earlier in the array.

If both the positive and negative values exist, return the positive number.
If no such pair exists, return -1.

Time Complexity: O(n log n) - sorting + nested traversal
Space Complexity: O(1) - auxiliary space (ignoring sorting internals)
*/

class Solution {
    public int findMaxK(int[] nums) {

        Arrays.sort(nums);

        for(int i=nums.length-1;i>=0;i--){

            int max=nums[i];

            for(int j=0;j<i;j++){
                if(max==Math.abs(nums[j]) && nums[j]<0){
                    return max;
                }
            }
        }
        return -1;

    }
}