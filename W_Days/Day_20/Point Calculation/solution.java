/*
Problem: Point Calculation
Platform: CodeChef
Problem Link: https://www.codechef.com/problems/POINTCAL

Approach:
Calculate the total points by multiplying a by 3
and b by 1, then add both results.

Time Complexity: O(1)
Space Complexity: O(1)
*/

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        System.out.println(a * 3 + b * 1);
    }
}