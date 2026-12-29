/*
Problem: 1352A. Sum of Round Numbers
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/1352/A

Approach:
Calculate the number of digits in n.
Extract each digit using modulo 10.
If the digit is non-zero, multiply it by its place value
and add the resulting round number to the ArrayList.
Print the count and all round numbers.

Time Complexity: O(log n) per test case
Space Complexity: O(log n)
*/

import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            ArrayList<Integer> arr = new ArrayList<>();
            int count = 0;

            int size = (int) Math.log10(n) + 1;

            int p = 0;

            while (n > 0 && p <= size) {
                int d = n % 10;

                if (d != 0) {
                    count++;
                    int j = (int) Math.pow(10, p);
                    j = j * d;
                    arr.add(j);
                }

                p++;

                n = n / 10;
            }

            System.out.println(count);

            for (int x : arr) {
                System.out.print(x + " ");
            }

            System.out.println();
            arr.clear();
        }
    }
}