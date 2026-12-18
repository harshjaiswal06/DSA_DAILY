/*
Problem: Weights
Platform: CodeChef
Problem Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/WGHTS

Approach:
Calculate the sum of all three weights.
If it equals the target weight, print YES.
Otherwise, check every pair and individual weight against the target.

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

            int w = sc.nextInt();

            int[] arr = new int[3];

            int sum = 0;

            for (int i = 0; i < 3; i++) {
                arr[i] = sc.nextInt();
                sum += arr[i];
            }

            if (sum == w) {
                System.out.println("YES");
                continue;
            }

            int flag = 0;

            for (int i = 0; i < 2; i++) {
                for (int j = i + 1; j < 3; j++) {

                    if ((arr[i] + arr[j]) == w || arr[i] == w || arr[j] == w) {
                        flag = 1;
                        break;
                    }
                }
            }

            if (flag == 1) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}