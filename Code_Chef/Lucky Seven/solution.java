/*
Problem: Lucky Seven
Platform: CodeChef
Problem Link: https://www.codechef.com/practice/course/basic-programming-concepts/DIFF500/problems/LUCKYSEVEN

Approach:
Read the input string and access the character at index length - 4.
Print that character.

Time Complexity: O(1)
Space Complexity: O(1)
*/

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        System.out.println(s.charAt(s.length() - 4));
    }
}