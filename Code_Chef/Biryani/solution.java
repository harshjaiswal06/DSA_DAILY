/*
Problem: Biryani
Platform: CodeChef
Problem Link: https://www.codechef.com/practice/course/basic-programming-concepts/DIFF500/problems/BIRYANI

Approach:
Read the number of test cases.
For each test case, read x and y.
Calculate and print their product.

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
            int y = sc.nextInt();

            System.out.println(x * y);
        }
    }
}