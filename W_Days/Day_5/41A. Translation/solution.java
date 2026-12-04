/*
Problem: 41A. Translation
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/41/A

Approach:
Check whether string p is the reverse of string s.

First, compare the lengths of both strings. If they are different,
print "NO".

Otherwise, traverse string s from right to left and compare each character
with string p from left to right.

If any character differs, print "NO".
If all characters match, print "YES".

Time Complexity: O(n)
Space Complexity: O(1) - auxiliary space
*/

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String s=sc.next();

        String p=sc.next();
        int flag=0;

        int pre=0;

        if(s.length()!=p.length()){
            System.out.println("NO");
            flag=1;
        }

        else {
        for(int i=s.length()-1;i>=0;i--){

            if(s.charAt(i)!=p.charAt(pre)){
                System.out.println("NO");
                flag=1;
                break;
            }
            pre++;
        }

    }
        if(flag!=1){
            System.out.println("YES");
        }
    }
}