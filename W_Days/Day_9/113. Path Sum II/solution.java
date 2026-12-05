/*
Problem: 113. Path Sum II
Platform: LeetCode
Problem Link: https://leetcode.com/problems/path-sum-ii/

Approach:
Use recursion and backtracking to find all root-to-leaf paths
whose sum equals targetSum.

1. Add the current node's value to sum and the path ArrayList.
2. If the current node is a leaf and sum equals targetSum,
   add a copy of the current path to the result.
3. Recursively explore the left and right subtrees.
4. Remove the last element from the path to backtrack.

A new ArrayList<>(ans) is used to store an independent copy
of the current path.

Time Complexity: O(n * h) - copying paths at qualifying leaves,
where n is the number of nodes and h is the tree height.
Space Complexity: O(n * h) - result storage in the worst case;
O(h) auxiliary recursion and path space.
*/

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {

       List<List<Integer>> arr = new ArrayList<>();

        List<Integer> ans =new ArrayList<>();

        recursion(root,targetSum,0,arr,ans);

        return arr;

    }

    public void recursion(TreeNode root,int target,int sum,List<List<Integer>>arr,List<Integer> ans){

        if(root==null){

             return;

        }

        sum+=root.val;

        ans.add(root.val);

        if(sum==target && root.left==null && root.right==null){

            //arr.add(List.copyOf(ans));
            //or 
            //arr.add(ans)
            //ans=new ArrayList<>();
            // but just return is destroyin the new created arrayList 
            // so we can do:
            arr.add(new ArrayList<>(ans));

        }


        recursion(root.left,target,sum,arr,ans);

        recursion(root.right,target,sum,arr,ans);

        ans.remove(ans.size()-1);
    }
}