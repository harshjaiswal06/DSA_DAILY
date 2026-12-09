/*
Problem: 1742A. Sum
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/1742/A

Approach:
For each test case, check whether the sum of any two
numbers equals the third number.
If any condition is true, print "YES"; otherwise, print "NO".

Time Complexity: O(1) per test case
Space Complexity: O(1)
*/

import java.util.*;

public class Main {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();

            if ((a + b) == c) {
                System.out.println("YES");
            }
            else if ((b + c) == a) {
                System.out.println("YES");
            }
            else if ((a + c) == b) {
                System.out.println("YES");
            }
            else {
                System.out.println("NO");
            }
        }
    }
}