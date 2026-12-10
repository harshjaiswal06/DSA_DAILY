/*
Problem: 1335A. Candies and Two Sisters
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/1335/A

Approach:
Calculate the number of ways to distribute candies such that
the first sister gets fewer candies than the second sister.

For odd n, the answer is n/2.
For even n, the answer is (n/2)-1.

Time Complexity: O(1) per test case
Space Complexity: O(1)
*/

import java.util.*;

public class Main {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            if (n <= 2) {
                System.out.println(0);
                continue;
            }

            int a = n / 2;

            long count = 0;

            if (n % 2 != 0) {
                count = a;
            }
            else {
                count = a - 1;
            }

            System.out.println(count);
        }
    }
}