/*
Problem: The Last Levels
Platform: CodeChef

Approach:
If the number of levels is less than 3, calculate the
total time directly.
Otherwise, calculate the time for every group of 3 levels,
including the break time, and then add the remaining levels.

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
            int z = sc.nextInt();

            if (x < 3) {
                System.out.println(x * y);
                continue;
            }

            int cc = 0;

            while ((x - 3) > 0) {

                cc += (3 * y);
                cc += z;
                x = x - 3;
            }

            if (x == 0) {
                System.out.println(cc);
            }
            else {
                cc += (x * y);
                System.out.println(cc);
            }
        }
    }
}