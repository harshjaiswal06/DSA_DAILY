/*
Problem: Postorder Traversal
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/postorder-traversal/1

Approach:
Use recursion to perform postorder traversal.

Follow the order:
1. Traverse the left subtree.
2. Traverse the right subtree.
3. Visit the root node and add its data to the ArrayList.

Time Complexity: O(n) - visits every node once.
Space Complexity: O(n) - result ArrayList and recursive call stack.
*/

/* Structure of Binary Tree Node
class Node {
    int data;
    Node left, right;
    Node(int val){
        data = val;
        left = right = null;
    }
}
*/

class Solution {
    public ArrayList<Integer> postOrder(Node root) {
        // code here

        ArrayList<Integer>arr=new ArrayList<>();

        recursion(root,arr);

        return arr;
    }

    public void recursion(Node root,ArrayList<Integer> arr){

        if(root==null)return;

        recursion(root.left,arr);

        recursion(root.right,arr);

        arr.add(root.data);
    }

}