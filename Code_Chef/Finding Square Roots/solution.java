/*
Problem: Finding Square Roots
Platform: CodeChef
Problem Link: https://www.codechef.com/problems/FSQRT

Approach:
For each test case, calculate the square root of n using Math.sqrt().
Convert the result to an integer to get the floor value.

Time Complexity: O(1) per test case
Space Complexity: O(1)
*/

import java.util.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            System.out.println((int) Math.sqrt(n));
        }
    }
}