/*
Problem: 1971A. My First Sorting Problem
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/1971/A

Approach:
Read two integers for each test case.
Compare them and print the smaller number first,
followed by the larger number.

Time Complexity: O(1) per test case
Space Complexity: O(1)
*/

import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int[] arr = new int[2];

            for (int i = 0; i < 2; i++) {
                arr[i] = sc.nextInt();
            }

            if (arr[0] < arr[1]) {
                System.out.println(arr[0] + " " + arr[1]);
            } else {
                System.out.println(arr[1] + " " + arr[0]);
            }
        }
    }
}