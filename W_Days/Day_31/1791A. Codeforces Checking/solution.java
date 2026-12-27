/*
Problem: 1791A. Codeforces Checking
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/1791/A

Approach:
Create an ArrayList containing all characters from the string "codeforces".
For each test case, check whether the given character exists in the list.
Print "YES" if it exists; otherwise, print "NO".

Time Complexity: O(1) per test case
Space Complexity: O(1)
*/

import java.util.*;

public class Main {
    public static void main(String args[]) {
        ArrayList<String> arr = new ArrayList<>(
            Arrays.asList("c", "o", "d", "e", "f", "r", "s")
        );

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            String n = sc.next();

            if (arr.contains(n)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}