/*
Problem: Cricket World Cup Qualifier
Platform: CodeChef
Problem Link: https://www.codechef.com/practice/course/basic-programming-concepts/DIFF500/problems/CWC23QUALIF

Approach:
Read the number of points scored.
If the points are greater than or equal to 12, print "YES".
Otherwise, print "NO".

Time Complexity: O(1)
Space Complexity: O(1)
*/

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();

        System.out.println(x >= 12 ? "YES" : "NO");
    }
}