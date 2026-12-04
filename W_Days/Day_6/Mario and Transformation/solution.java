/*
Problem: Mario and Transformation
Platform: CodeChef
Problem Link: https://www.codechef.com/problems/TRANSFORM

Approach:
Initially, Mario is NORMAL.
For every mushroom eaten, his state changes in a cycle:
NORMAL -> HUGE -> SMALL -> NORMAL.

Use a loop to simulate these three states.
After n transformations, print the final state.

Time Complexity: O(n) per test case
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
        Scanner sc=new Scanner (System.in);

        int t=sc.nextInt();

        while(t-->0){

            int n=sc.nextInt();

            int st=0;

            int p=1;

            while(p<=n){

                if(st==2){
                    st=0;
                }
                else{
                    st++;
                }
                p++;
            }

            if(st==0)System.out.println("NORMAL");

            else if(st==1)System.out.println("HUGE");

            else System.out.println("SMALL");
        }

    }
}