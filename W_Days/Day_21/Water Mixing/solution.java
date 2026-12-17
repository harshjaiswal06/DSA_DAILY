/*
Problem: Water Mixing
Platform: CodeChef
Problem Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/WTRMIXING

Approach:
Adjust the current temperature one degree at a time.
Use hot water when the current temperature is below the target
and cold water when it is above the target.
Print YES if the target temperature is reached, otherwise NO.

Time Complexity: O(|total - curr|) per test case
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

            int curr = sc.nextInt();
            int total = sc.nextInt();
            int x = sc.nextInt();

            int u = 0;

            int y = sc.nextInt();

            while (curr != total) {

                if (curr < total) {

                    if (x > 0) {
                        x--;
                        curr++;
                    } else {
                        System.out.println("NO");
                        u = 1;
                        break;
                    }
                } else if (curr > total) {

                    if (y > 0) {
                        y--;
                        curr--;
                    } else {
                        System.out.println("NO");
                        u = 1;
                        break;
                    }
                }
            }

            if (curr == total && u == 0) {
                System.out.println("YES");
            } else if (curr != total && u == 0) {
                System.out.println("NO");
            }
        }
    }
}