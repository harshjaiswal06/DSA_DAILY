/*
Problem: 1926A. Vlad and the Best of Five
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/1926/A

Approach:
Count the occurrences of 'A' and 'B' in the string.
Print 'A' if its count is greater; otherwise, print 'B'.

Time Complexity: O(1) per test case (5 characters)
Space Complexity: O(1)
*/

import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            String s = sc.next();

            int a = 0;
            int b = 0;

            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) == 'A') {
                    a++;
                } else {
                    b++;
                }
            }

            System.out.println(a > b ? "A" : "B");
        }
    }
}