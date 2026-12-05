/*
Problem: 107. Binary Tree Level Order Traversal II
Platform: LeetCode
Problem Link: https://leetcode.com/problems/binary-tree-level-order-traversal-ii/

Approach:
Use Breadth-First Search (BFS) with a Queue to traverse the binary tree level by level.

1. Insert the root node into the queue.
2. Process all nodes at the current level.
3. Add their left and right children to the queue.
4. Store each level in a separate ArrayList.
5. Reverse the final list to get bottom-up level order traversal.

Time Complexity: O(n) - visits every node once.
Space Complexity: O(n) - for the queue and result list.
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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {

        List<List<Integer>> arr=new ArrayList<>();

        List<Integer> ans= new ArrayList<>();

        Queue<TreeNode>q=new ArrayDeque<>();

        if(root==null)return arr;

        q.offer(root);

        while(!q.isEmpty()){

            int s=q.size();

            for(int i=0;i<s;i++){

                TreeNode curr=q.poll();

                if(curr.left!=null)q.offer(curr.left);

                if(curr.right!=null)q.offer(curr.right);

                ans.add(curr.val);
            }

            arr.add(new ArrayList<>(ans));
            ans.clear();

        }
        Collections.reverse(arr);

        return arr;
    }
}