/*
Problem: 1999A. A+B Again?
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/1999/A

Approach:
Read the number for each test case.
Extract the last digit using modulo 10.
Extract the first digit using integer division by 10.
Print the sum of both digits.

Time Complexity: O(1) per test case
Space Complexity: O(1)
*/

import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        while (n-- > 0) {
            int p = sc.nextInt();

            int j = p % 10;

            p = p / 10;

            System.out.println(j + p);
        }
    }
}