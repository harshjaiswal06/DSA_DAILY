/*
Problem: 2236. Root Equals Sum of Children
Platform: LeetCode
Problem Link: https://leetcode.com/problems/root-equals-sum-of-children/

Approach:
Add the values of the left and right child and check whether their sum equals the root value.

Time Complexity: O(1)
Space Complexity: O(1)
*/

class Solution {
    public boolean checkTree(TreeNode root) {
        return root.left.val + root.right.val == root.val;
    }
}