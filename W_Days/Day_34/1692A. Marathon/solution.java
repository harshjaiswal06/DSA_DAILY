/*
Problem: 1692A. Marathon
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/1692/A

Approach:
Store the four distances in an array.
Compare the first distance with the remaining distances.
Count how many distances are greater than the first distance.
Print the count for each test case.

Time Complexity: O(1) per test case
Space Complexity: O(1)
*/

import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = 4;

            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            int j = arr[0];

            int count = 0;

            for (int x : arr) {
                if (x > j) {
                    count++;
                }
            }

            System.out.println(count);
        }
    }
}