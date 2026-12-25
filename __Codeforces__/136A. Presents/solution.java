/*
Problem: 136A. Presents
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/136/A

Approach:
Create an answer array of size n + 1.
For each person i, store their position (i + 1) at the index
corresponding to the person who gave them a present.
Print the answer array from index 1 to n.

Time Complexity: O(n)
Space Complexity: O(n)
*/

import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] ans = new int[n + 1];

        ans[0] = -1;

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            ans[arr[i]] = i + 1;
        }

        for (int x : ans) {
            if (x < 0) {
                continue;
            }

            System.out.print(x + " ");
        }
    }
}