/*
Problem: AP Term
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/arithmetic-progression-term/1

Approach:
Use the nth term formula of an Arithmetic Progression:
nth term = a + (n - 1) * d

Here:
a = First term
d = Common difference
n = Term position

Time Complexity: O(1)
Space Complexity: O(1)
*/

import java.util.Scanner;

class GFG {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int d = sc.nextInt();
        int n = sc.nextInt();

        // AP formula for nth term
        System.out.println(a + (n - 1) * d);
    }
}