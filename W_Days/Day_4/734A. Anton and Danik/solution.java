/*
Problem: 734A. Anton and Danik
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/734/A

Approach:
Count the number of times Anton (A) won.
The remaining wins belong to Danik (D).

If Anton's wins are greater, print "Anton".
If both have equal wins, print "Friendship".
Otherwise, print "Danik".

Time Complexity: O(n)
Space Complexity: O(1)
*/

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();

        String s=sc.next();

        int countA=0;

        for(int i=0;i<s.length();i++){

            if(s.charAt(i)=='A'){
                countA++;
            }
        }

        if(countA>s.length()-countA){
            System.out.println("Anton");
        }
        else if(countA==s.length()-countA){
            System.out.println("Friendship");
        }
        else{
            System.out.println("Danik");
        }
    }
}