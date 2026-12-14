/*
Problem: Valentine is Coming
Platform: CodeChef
Problem Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/VALENTINE

Approach:
If x is smaller than y, print 0.
Otherwise, use integer division x/y to calculate the result.

Time Complexity: O(1) per test case
Space Complexity: O(1)
*/

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int x = sc.nextInt();
            int y = sc.nextInt();

            if (x < y) {
                System.out.println(0);
                continue;
            }
            else {
                System.out.println(x / y);
            }
        }
    }
}