/*
Problem: Fill Candies
Platform: CodeChef


Approach:
Calculate the maximum number of candies that can be filled
in one bag (k * m).

If the total candies fit in one bag, print 1.
Otherwise, repeatedly subtract the capacity of one bag
and count the number of bags required.

Time Complexity: O(candy / (k * m)) per test case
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

            int candy = sc.nextInt();
            int k = sc.nextInt();
            int m = sc.nextInt();

            if (candy <= k * m) {
                System.out.println(1);
            }
            else if (candy > k * m) {

                int count = 1;

                while (candy > (k * m)) {
                    count++;
                    candy -= k * m;
                }

                System.out.println(count);
            }
        }
    }
}