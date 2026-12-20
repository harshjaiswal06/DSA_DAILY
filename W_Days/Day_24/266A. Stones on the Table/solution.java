/*
Problem: 266A. Stones on the Table
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/266/A

Approach:
Traverse the string starting from the second character.
Compare each character with the previous one.
If both are equal, increment the count.
Print the total number of removals required.

Time Complexity: O(n)
Space Complexity: O(1)
*/

import java.util.*;

public class Main {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        String s = sc.next();

        int count = 0;

        for (int i = 1; i < s.length(); i++) {

            if (s.charAt(i - 1) == s.charAt(i)) {
                count++;
            }
        }

        System.out.println(count);
    }
}