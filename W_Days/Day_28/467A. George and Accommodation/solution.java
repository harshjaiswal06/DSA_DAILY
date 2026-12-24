/*
Problem: 467A. George and Accommodation
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/467/A

Approach:
Read the current number of occupants (p) and the total room capacity (y).
If the difference between them is at least 2, the room has enough
free space for George and his friend.
Count all such rooms and print the result.

Time Complexity: O(n)
Space Complexity: O(1)
*/

import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int count = 0;

        int t = sc.nextInt();

        while (t-- > 0) {
            int p = sc.nextInt();
            int y = sc.nextInt();

            if (Math.abs(p - y) >= 2) {
                count++;
            }
        }

        System.out.println(count);
    }
}