/*
Problem: 3190. Find Minimum Operations to Make All Elements Divisible by Three
Platform: LeetCode
Problem Link: https://leetcode.com/problems/find-minimum-operations-to-make-all-elements-divisible-by-three/

Approach:
Traverse the array and check each element.
If an element is already divisible by 3, no operation is needed.
Otherwise, one operation (increment or decrement by 1)
is sufficient to make it divisible by 3.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public int minimumOperations(int[] nums) {

        int count = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] % 3 == 0) {
                count += 0;
            }
            else if ((nums[i] + 1) % 3 == 0) {
                count++;
            }
            else if ((nums[i] - 1) % 3 == 0) {
                count++;
            }
        }

        return count;
    }
}