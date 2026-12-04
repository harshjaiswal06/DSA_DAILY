/*
Problem: Inorder Traversal
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/inorder-traversal/1

Approach:
Use recursion to perform inorder traversal.

Follow the order:
1. Traverse the left subtree.
2. Visit the root node and add its data to the ArrayList.
3. Traverse the right subtree.

Time Complexity: O(n) - visits every node once.
Space Complexity: O(n) - result ArrayList and recursive call stack.
*/

/* Structure of Binary Tree Node
class Node {
    int data;
    Node left, right;
    Node(int item){
        data = item;
        left = right = null;
    }
}*/

class Solution {
    public ArrayList<Integer> inOrder(Node root) {
        // code here

        ArrayList<Integer>arr=new ArrayList<>();

        return recursion(root,arr);

    }

    public ArrayList<Integer> recursion(Node root,ArrayList<Integer>arr){

        if(root==null){
            return arr;
        }

        recursion(root.left,arr);

        arr.add(root.data);

        recursion(root.right,arr);

        return arr;
    }
}