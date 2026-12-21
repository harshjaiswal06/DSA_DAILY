/*
Problem: Chef Eren
Platform: CodeChef
Problem Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/CHEFEREN

Approach:
Count the number of even and odd integers from 1 to N.
Multiply the even count by the cost of an even-numbered item (B)
and the odd count by the cost of an odd-numbered item (C).
Add both costs to get the total.

Time Complexity: O(N) per test case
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
            int[] arr = new int[3];

            for (int i = 0; i < 3; i++) {
                arr[i] = sc.nextInt();
            }

            int e = 0, o = 0;

            for (int i = 1; i <= arr[0]; i++) {
                if (i % 2 == 0) {
                    e++;
                } else {
                    o++;
                }
            }

            System.out.println(e * arr[1] + o * arr[2]);
        }
    }
}