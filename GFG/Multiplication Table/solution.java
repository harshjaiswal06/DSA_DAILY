/*
Problem: Multiplication Table
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/multiplication-table/1

Approach:
Read the number n and use a loop from 1 to 10.
Print the product of n and the current loop variable.

Time Complexity: O(1)
Space Complexity: O(1)
*/

import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.print(n * i + " ");
        }
    }
}