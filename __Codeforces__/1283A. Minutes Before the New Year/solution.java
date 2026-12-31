/*
Problem: 1283A. Minutes Before the New Year
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/1283/A

Approach:
Calculate the remaining minutes in the current hour.
Calculate the remaining hours until midnight.
Add 60 minutes for each remaining hour.
Print the total remaining minutes.

Time Complexity: O(1) per test case
Space Complexity: O(1)
*/

import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int h = sc.nextInt();
            int m = sc.nextInt();

            int rm = 60 - m;
            int rh = 24 - h - 1;

            int count = rm;

            while (rh-- > 0) {
                count += 60;
            }

            System.out.println(count);
        }
    }
}