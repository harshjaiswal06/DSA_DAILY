/*
Problem: 520A. Pangram
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/520/A

Approach:
Convert the string to lowercase and count the frequency
of each alphabet character using an array.
If every character appears at least once, print YES;
otherwise, print NO.

Time Complexity: O(n)
Space Complexity: O(1)
*/

import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String s = sc.next();

        int flag = 0;
        s = s.toLowerCase();

        int[] arr = new int[26];

        for (int i = 0; i < n; i++) {
            arr[s.charAt(i) - 'a']++;
        }

        for (int i : arr) {
            if (i < 1) {
                System.out.println("NO");
                flag = 1;
                break;
            }
        }

        if (flag == 0) {
            System.out.println("YES");
        }
    }
}