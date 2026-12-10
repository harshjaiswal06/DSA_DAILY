/*
Problem: Blackjack
Platform: CodeChef

Approach:
Calculate the remaining score needed to reach 21:
total = 21 - (a + b).

If the remaining score is at most 10, print it.
Otherwise, print -1.

Time Complexity: O(1) per test case
Space Complexity: O(1)
*/

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int a = sc.nextInt();
            int b = sc.nextInt();

            int total = 21 - (a + b);

            if (total <= 10) {
                System.out.println(total);
            }
            else {
                System.out.println(-1);
            }
        }
    }
}