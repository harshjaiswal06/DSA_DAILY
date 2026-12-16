/*
Problem: 2009A. Minimize!
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/2009/A

Approach:
Iterate through all values from a to b and calculate the sum of distances from both endpoints.
Keep track of the minimum sum and print it for each test case.

Time Complexity: O(b - a + 1) per test case
Space Complexity: O(1)
*/

import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();

            int max = Integer.MAX_VALUE;

            for (int i = a; i <= b; i++) {
                int sum = (i - a) + (b - i);

                max = Math.min(sum, max);
            }

            System.out.println(max);
        }
    }
}