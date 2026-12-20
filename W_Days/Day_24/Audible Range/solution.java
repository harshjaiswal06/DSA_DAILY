/*
Problem: Audible Range
Platform: CodeChef
Problem Link: https://www.codechef.com/practice/course/basic-programming-concepts/DIFF500/problems/AUDIBLE

Approach:
Check whether the given frequency lies within the audible range (67 to 45000).
If it does, print YES; otherwise, print NO.

Time Complexity: O(1) per test case
Space Complexity: O(1)
*/

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        // your code goes here

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            if (n >= 67 && n <= 45000) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}