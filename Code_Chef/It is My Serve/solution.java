/*
Problem: It is My Serve
Platform: CodeChef
Problem Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/MYSERVE

Approach:
Calculate the total points and divide by 2 to determine
the number of completed groups.
If the number of groups is even, print "Alice".
Otherwise, print "Bob".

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

            int a = sc.nextInt();
            int b = sc.nextInt();

            int total = a + b;
            int groups = total / 2;

            if (groups % 2 == 0) {
                System.out.println("Alice");
            }
            else {
                System.out.println("Bob");
            }
        }
    }
}