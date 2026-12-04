/*
Problem: Max and Min Element in Binary Tree
Platform: GeeksforGeeks
Problem Link: https://practice.geeksforgeeks.org/problems/max-and-min-element-in-binary-tree/1

Approach:
Use recursion to find the maximum and minimum values in the binary tree.

For each node:
1. Recursively find the maximum in the left and right subtrees.
2. Compare both values with the current node's data.
3. Repeat the same process for finding the minimum.

Base Cases:
- For maximum, return 0 if the node is null.
- For minimum, return Integer.MAX_VALUE if the node is null.

Time Complexity: O(n) - visits every node once.
Space Complexity: O(h) - recursive call stack, where h is tree height.
*/

/* Structure of Binary Tree Node
class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        this.left = this.right = null;
    }
}*/

import java.util.*;

class Solution {
    public static int findMax(Node root) {
        // code here

        if(root==null) return 0;

        int left=findMax(root.left);

        int right=findMax(root.right);

        return Math.max(root.data,Math.max(left,right));
    }

    public static int findMin(Node root) {
        // code here

        if(root==null) return Integer.MAX_VALUE;//for the smallest problem we have given answer which is if null then 0

        int left=findMin(root.left);

        int right=findMin(root.right);

        return Math.min(root.data,Math.min(left,right));

    }
}