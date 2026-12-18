/*
Problem: 443A. Anton and Letters
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/443/A

Approach:
Convert the input string to lowercase.
Use a frequency array of size 26 to track distinct English letters.
Count the letters whose frequency is non-zero.

Time Complexity: O(n)
Space Complexity: O(1)
*/

import java.util.*;

public class Main {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        s = s.toLowerCase();

        int[] arr = new int[26];

        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            if (c >= 97 && c <= 122) {
                arr[c - 97]++;
            }
        }

        int count = 0;

        for (int j : arr) {
            if (j != 0) {
                count++;
            }
        }

        System.out.println(count);
    }
}