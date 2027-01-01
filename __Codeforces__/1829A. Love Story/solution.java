/*
Problem: 1829A. Love Story
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/1829/A

Approach:
Read the number of test cases.
For each test case, compare the input string with "codeforces".
Count the positions where the characters differ.
Print the total count.

Time Complexity: O(1) per test case (10 characters)
Space Complexity: O(1)
*/

import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        while (n-- > 0) {
            String s = sc.next();

            String h = "codeforces";

            int count = 0;

            for (int i = 0; i < h.length(); i++) {
                if (s.charAt(i) != h.charAt(i)) {
                    count++;
                }
            }

            System.out.println(count);
        }
    }
}