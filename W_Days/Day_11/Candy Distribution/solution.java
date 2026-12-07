/*
Problem: Candy Distribution
Platform: CodeChef
Problem Link: https://www.codechef.com/problems/CANDYDIST

Approach:
Check whether n is divisible by take.
If it is, check whether the quotient (n / take) is even.
If both conditions are satisfied, print "YES"; otherwise, print "NO".

Time Complexity: O(1) per test case
Space Complexity: O(1)
*/

import java.util.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            int take = sc.nextInt();

            if (n % take == 0 && (n / take) % 2 == 0)
                System.out.println("YES");

            else
                System.out.println("NO");
        }
    }
}