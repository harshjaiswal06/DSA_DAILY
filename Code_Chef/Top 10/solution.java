/*
Problem: Top 10
Platform: CodeChef
Problem Link: https://www.codechef.com/practice/course/basic-programming-concepts/DIFF500/problems/TOP10

Approach:
Read the value of n for each test case.
If n is greater than 10, print "NO".
Otherwise, print "YES".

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

            if (n > 10) {
                System.out.println("NO");
            } else {
                System.out.println("YES");
            }
        }
    }
}