/*
Problem: Small Factorials
Platform: CodeChef
Problem Link: https://www.codechef.com/problems/FCTRL2

Approach:
Use BigInteger to calculate the factorial because factorial values can
become very large and exceed the range of int and long.

Initialize sum to 1 and multiply it by every integer from 2 to n.
Print the resulting factorial for each test case.

Time Complexity: O(n) multiplications (excluding BigInteger arithmetic cost)
Space Complexity: O(1) auxiliary variables (excluding BigInteger storage)
*/

import java.util.*;
import java.lang.*;
import java.io.*;
import java.math.BigInteger;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        // your code goes here

        Scanner sc=new Scanner(System.in);

        int t=sc.nextInt();

        while(t-->0){

            int n=sc.nextInt();

            BigInteger sum=BigInteger.ONE;

            for(int i=2;i<=n;i++){
                sum=sum.multiply(BigInteger.valueOf(i));
            }

            System.out.println(sum);
        }

    }
}