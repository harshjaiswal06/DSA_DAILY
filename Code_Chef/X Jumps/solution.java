/*
Problem: X Jumps
Platform: CodeChef
Problem Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/XJUMP

Approach:
Keep reducing x until it becomes 0.
If x - y is non-negative, perform a jump of y units
and increment the count.
Otherwise, reduce x by 1 and increment the count.

Time Complexity: O(x) per test case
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

            int count = 0;

            while (x > 0) {

                if (x - y >= 0) {
                    x = x - y;
                    count++;
                    continue;
                }
                else {
                    count++;
                    x--;
                }
            }

            System.out.println(count);
        }
    }
}