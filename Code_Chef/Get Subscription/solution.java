/*
Problem: Get Subscription
Platform: CodeChef
Problem Link: https://www.codechef.com/practice/course/basic-programming-concepts/DIFF500/problems/SUBSCRIBE

Approach:
Read the value of n.
If n is greater than 30, print "YES".
Otherwise, print "NO".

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
            int n = sc.nextInt();

            if (n > 30) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}