/*
Problem: Finding Shoes
Platform: CodeChef
Problem Link: https://www.codechef.com/problems/SHOES

Approach:
Chef needs N pairs of shoes, meaning N left shoes and N right shoes.

He already has M left shoes.
First, count the N right shoes he needs to buy.
Then, if he has fewer than N left shoes, count the remaining left shoes he needs to buy.

The total number of shoes to buy is calculated using count.

Time Complexity: O(N + max(0, N-M))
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

            int l=sc.nextInt();

            int r=0;

            int count=0;

            while(r!=n){
                r++;
                count++;
            }

            while(n>l){
                l++;
                count++;
            }

            System.out.println(count);
        }
    }
}