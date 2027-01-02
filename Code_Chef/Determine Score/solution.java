/*
Problem: Determine Score
Platform: CodeChef
Problem Link: https://www.codechef.com/practice/course/basic-programming-concepts/DIFF500/problems/DETSCORE

Approach:
Read the values x and n for each test case.
Divide x by 10 to get the score per unit.
Multiply it by n and print the result.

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
            int n = sc.nextInt();

            x = x / 10;

            System.out.println(x * n);
        }
    }
}