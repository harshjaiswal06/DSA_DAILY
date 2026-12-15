/*
Problem: 133A. HQ9+
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/133/A

Approach:
Traverse the input string and check whether it contains
any of the characters 'H', 'Q', or '9'.

If any of these characters is found, print "YES".
Otherwise, print "NO".

Time Complexity: O(n)
Space Complexity: O(1)
*/

import java.util.*;

public class Main {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        int k = 0;
        int p = 0;

        while (p < s.length()) {

            if (s.charAt(p) == 'H' || s.charAt(p) == '9' || s.charAt(p) == 'Q') {
                System.out.println("YES");
                k++;
            }

            p++;
        }

        if (k == 0) {
            System.out.println("NO");
        }
    }
}