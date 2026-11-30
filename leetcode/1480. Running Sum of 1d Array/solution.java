/*
Problem: 1480. Running Sum of 1d Array
Platform: LeetCode
Problem Link: https://leetcode.com/problems/running-sum-of-1d-array/

Approach:
Traverse the array from left to right while maintaining a running sum.
Add the current element to sum and update nums[i] with the accumulated sum.
Since the array is modified in place, return the same array.

Time Complexity: O(n)
Space Complexity: O(1) - auxiliary space
*/

class Solution {
    public int[] runningSum(int[] nums) {

        int sum=0;

        for(int i=0;i<nums.length;i++){

            if(i==0){
                sum+=nums[i];
                nums[i]=sum;
                continue;
            }

            sum=sum+nums[i];

            nums[i]=sum;

        }

        return nums;

    }
}