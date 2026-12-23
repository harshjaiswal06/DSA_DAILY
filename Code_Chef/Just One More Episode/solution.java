/*
Problem: Just One More Episode
Platform: CodeChef
Problem Link: https://www.codechef.com/practice/course/basic-programming-concepts/DIFF500/problems/ONEMORE

Approach:
Read the available time x.
If x is less than or equal to 24, print "NO".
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
            int x = sc.nextInt();

            if (x <= 24) {
                System.out.println("NO");
            } else {
                System.out.println("YES");
            }
        }
    }
}