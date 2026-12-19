/*
Problem: Output Format
Platform: CodeChef
Problem Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/CHEFAPPS

Approach:
Calculate the remaining storage after installing both applications.
If both fit, print 0.
Otherwise, check whether removing either application is enough.
If neither works, print 2.

Time Complexity: O(1) per test case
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

            int[] arr = new int[4];

            for (int i = 0; i < 4; i++) {
                arr[i] = sc.nextInt();
            }

            int curr = arr[1] + arr[2];

            if (arr[0] - curr >= arr[3]) {
                System.out.println(0);
            } else {

                if (arr[0] - arr[1] >= arr[3] || arr[0] - arr[2] >= arr[3]) {
                    System.out.println(1);
                } else {
                    System.out.println(2);
                }
            }
        }
    }
}