/*
Problem: 1154A. Restoring Three Numbers
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/1154/A

Approach:
Read the four given values and sort them in ascending order.
The largest value represents the sum of all three original numbers.
Subtract each of the first three values from the largest value
to obtain the three original numbers.
Print the results.

Time Complexity: O(1) - sorting a fixed-size array
Space Complexity: O(1)
*/

import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[4];

        for (int i = 0; i < 4; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        int ts = arr[3];

        int n1 = arr[3] - arr[0];

        int n2 = arr[3] - arr[1];

        int n3 = arr[3] - arr[2];

        System.out.println(n1 + " " + n2 + " " + n3);
    }
}