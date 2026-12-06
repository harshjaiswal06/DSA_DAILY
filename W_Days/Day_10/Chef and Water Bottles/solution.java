/*
Problem: Chef and Water Bottles
Platform: CodeChef
Problem Code: CHEFBOTTLE
Problem Link: https://www.codechef.com/START30B/problems/CHEFBOTTLE

Approach:
If the total water is less than x, print 0.
Otherwise, repeatedly fill bottles until either
the water runs out or all n bottles are filled.

Time Complexity: O(min(n, total / x)) per test case
Space Complexity: O(1)
*/

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        // your code goes here
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            int x = sc.nextInt();

            int total = sc.nextInt();

            if (total < x) {
                System.out.println(0);
                continue;
            }

            int count = 0;

            while ((total - x) >= 0 && n != 0) {

                total = total - x;
                n--;
                count++;
            }

            System.out.println(count);
        }
    }
}