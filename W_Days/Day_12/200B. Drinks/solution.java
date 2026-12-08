/*
Problem: 200B. Drinks
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/200/B

Approach:
Calculate the sum of the juice percentages of all drinks.
Divide the sum by the total number of drinks to get the average percentage.
Print the result with 12 decimal places.

Time Complexity: O(n)
Space Complexity: O(1)
*/

import java.util.*;

public class Main {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int j = n;

        int sum = 0;

        while (n-- > 0) {
            sum += sc.nextInt();
        }

        double h = (((double) sum) / j * 1.0);

        System.out.printf("%.12f", h);
    }
}