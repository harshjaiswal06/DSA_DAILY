/*
Problem: Ludo
Platform: CodeChef
Problem Link: https://www.codechef.com/practice/course/basic-programming-concepts/DIFF500/problems/LUDO

Approach:
Read the number of test cases.
For each test case, check whether n is equal to 6.
Print "YES" if it is 6; otherwise, print "NO".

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

            System.out.println(n == 6 ? "YES" : "NO");
        }
    }
}