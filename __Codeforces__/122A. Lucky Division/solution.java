/*
Problem: 122A. Lucky Division
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/122/A

Approach:
Iterate through numbers from 1 to n.
Check whether each number contains only lucky digits (4 and 7).
If a lucky number divides n completely, print YES.
Otherwise, print NO.

Time Complexity: O(n log n)
Space Complexity: O(1)
*/

import java.util.*;

public class Main {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("NO");
            return;
        }

        for (int i = 1; i <= n; i++) {

            int check = i;
            int count = 0;

            while (check > 0) {

                if (check % 10 == 4 || check % 10 == 7) {
                    count++;
                }

                check = check / 10;
            }

            if (count == (int) Math.log10(i) + 1 && n % i == 0) {
                System.out.println("YES");
                return;
            }
        }

        System.out.println("NO");
    }
}