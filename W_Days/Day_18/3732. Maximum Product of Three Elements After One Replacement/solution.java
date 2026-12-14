/*
Problem: 3732. Maximum Product of Three Elements After One Replacement
Platform: LeetCode
Problem Link: https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/

Approach:
Sort the array and find the two largest absolute values.
Multiply them by 10^5 to get the maximum possible product.

Time Complexity: O(n log n)
Space Complexity: O(1) - excluding sorting internals
*/

import java.util.*;

class Solution {
    public long maxProduct(int[] nums) {

        Arrays.sort(nums);

        int first = 0;
        int second = 0;

        for (int i = 0; i < nums.length; i++) {

            int curr = Math.abs(nums[i]);

            if (curr > first) {
                second = first;
                first = curr;
            }
            else if (curr > second) {
                second = curr;
            }
        }

        return (long) first * second * 100000;
    }
}