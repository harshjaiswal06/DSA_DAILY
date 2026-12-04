/*
Problem: Bath in Winters
Platform: CodeChef
Problem Code: BATH
Problem Link: https://www.codechef.com/problems/BATH

Approach:
Each person requires 2*y units of water for a bath.
Calculate how many people can take a bath using integer division
of the total water x by 2*y.

Time Complexity: O(1) per test case
Space Complexity: O(1)
*/

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        // your code goes here

        Scanner sc=new Scanner(System.in);

        int t =sc.nextInt();

        while(t-->0){

            int x=sc.nextInt();

            int y=sc.nextInt();

            int count =0;

            if(2*y>x){
                System.out.println(count);
                continue;
            }

            y=2*y;

            System.out.println(x/y);
        }
    }
}