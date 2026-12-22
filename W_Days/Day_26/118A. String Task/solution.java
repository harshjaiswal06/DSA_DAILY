/*
Problem: 118A. String Task
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/118/A

Approach:
Convert the input string to lowercase.
Skip all vowels (a, e, i, o, u, y).
For every remaining character, prepend a dot and append it to the answer.
Print the resulting string.

Time Complexity: O(n)
Space Complexity: O(n)
*/

import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        String ans = "";

        s = s.toLowerCase();

        ArrayList<Character> srr = new ArrayList<>(
            Arrays.asList('a', 'e', 'i', 'o', 'u', 'y')
        );

        for (int i = 0; i < s.length(); i++) {
            if (!srr.contains(s.charAt(i))) {
                ans += "." + (s.charAt(i) + "");
            }
        }

        System.out.println(ans);
    }
}