/*
Problem: Ferris Wheel Rides
Platform: CodeChef
Problem Link: [Link not verified]

Approach:
Read the number of people (n), cost per ride (p), and available budget (y).

If n is greater than or equal to 5, decrease n by 1.
Calculate the total cost by multiplying n with p.

If the total cost is within the available budget y, print "YES".
Otherwise, print "NO".

Time Complexity: O(1)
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

        int n=sc.nextInt();

        int p=sc.nextInt();

        int y=sc.nextInt();

        if(n>=5){
            n=n-1;
        }

        int sum=n*p;

        if(sum<=y){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }

    }
}