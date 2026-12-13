/*
Problem: 705A. Hulk
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/705/A

Approach:
Alternate between "I hate" and "I love" based on the
position.
For every position except the last, append "that".
For the last position, append "it".

Time Complexity: O(n)
Space Complexity: O(n)
*/

import java.util.*;

public class Main {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        String ans = "";

        int i = 0;

        while (i != n) {
            i++;

            if (i % 2 != 0 && i != n) {
                ans += "I hate that ";
            }
            else if (i % 2 == 0 && i != n) {
                ans += "I love that ";
            }
            else if (i % 2 != 0 && i == n) {
                ans += "I hate it";
            }
            else if (i % 2 == 0 && i == n) {
                ans += "I love it";
            }
        }

        System.out.println(ans);
    }
}