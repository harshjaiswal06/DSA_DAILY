/*
Problem: Preorder Traversal
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/preorder-traversal/1

Approach:
Use recursion to perform preorder traversal.

Follow the order:
1. Visit the root node and add its data to the ArrayList.
2. Traverse the left subtree.
3. Traverse the right subtree.

The ArrayList is a reference type, so modifications made inside
the recursive function are reflected in the original ArrayList.

Time Complexity: O(n) - visits every node once.
Space Complexity: O(n) - result ArrayList and recursive call stack.
*/

/* Structure of Tree Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}*/

class Solution {
    public ArrayList<Integer> preOrder(Node root) {
        //  code here

        ArrayList<Integer>arr=new ArrayList<>();

        recursion(root,arr);

        //arrayList is a reference type so changing it anywhere will change the original

        return arr;
    }

    public void recursion(Node root,ArrayList<Integer>arr){

        if(root==null)return;

        arr.add(root.data);

        recursion(root.left,arr);

        recursion(root.right,arr);
    }
}