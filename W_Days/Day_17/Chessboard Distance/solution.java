/*
Problem: Chessboard Distance
Platform: CodeChef
Problem Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/CHESSDIST

Approach:
Calculate the absolute differences between the x-coordinates
and y-coordinates.
The minimum number of king moves required is the maximum
of these two differences.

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

            int x1 = sc.nextInt();
            int y1 = sc.nextInt();

            int x2 = sc.nextInt();
            int y2 = sc.nextInt();

            int p = Math.abs(x1 - x2);
            int y = Math.abs(y1 - y2);

            System.out.println(Math.max(p, y));
        }
    }
}