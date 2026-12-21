/*
Problem: 469A. I Wanna Be the Guy
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/469/A

Approach:
Store the levels that Little X can pass in an ArrayList.
Add the levels that Little Y can pass, avoiding duplicates.
Check whether all levels from 1 to n are present.
If all levels are covered, print "I become the guy.";
otherwise, print "Oh, my keyboard!".

Time Complexity: O(n * (n2 + n3 + n))
Space Complexity: O(n2 + n3)
*/

import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Integer> arr = new ArrayList<>();

        int n2 = sc.nextInt();

        for (int i = 0; i < n2; i++) {
            int j = sc.nextInt();
            arr.add(j);
        }

        int n3 = sc.nextInt();

        for (int i = 0; i < n3; i++) {
            int j = sc.nextInt();

            if (!arr.contains(j)) {
                arr.add(j);
            }
        }

        int count = 0;

        for (int i = 0; i < n; i++) {
            if (arr.contains(i + 1)) {
                count++;
            }
        }

        if (count == n) {
            System.out.println("I become the guy.");
        } else {
            System.out.println("Oh, my keyboard!");
        }
    }
}