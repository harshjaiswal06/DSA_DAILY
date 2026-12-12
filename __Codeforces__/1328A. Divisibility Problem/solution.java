/*
Problem: 1328A. Divisibility Problem
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/1328/A

Approach:
If a is divisible by b, print 0.
Otherwise, calculate the remainder of a divided by b
and find how much needs to be added to make a divisible by b.

Time Complexity: O(1) per test case
Space Complexity: O(1)
*/

import java.util.*;

public class Main {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int a = sc.nextInt();
            int b = sc.nextInt();

            int p = -1;
            int count = 0;

            if (a > b) {

                if (a % b == 0) {
                    p = 0;
                }
                else {
                    int c = a % b;
                    p = b - c;
                }
            }
            else {
                p = b - a;
            }

            if (p != -1) {
                System.out.println(p);
            }
        }
    }
}