/*
Problem: Double Rent
Platform: CodeChef
Problem Link: https://www.codechef.com/practice/course/basic-programming-concepts/DIFF500/problems/DOUBLERENT

Approach:
Read the given rent amount n.
Multiply it by 2 to calculate the doubled rent.
Print the result.

Time Complexity: O(1)
Space Complexity: O(1)
*/

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println(n * 2);
    }
}