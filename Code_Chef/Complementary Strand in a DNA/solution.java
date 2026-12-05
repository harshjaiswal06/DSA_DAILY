/*
Problem: Complementary Strand in a DNA
Platform: CodeChef
Problem Link: https://www.codechef.com/problems/COMDNA

Approach:
Read the DNA strand and construct its complementary strand.

Apply the following DNA base-pairing rules:
A -> T
T -> A
C -> G
G -> C

Traverse the string character by character and append the
corresponding complementary character to the answer.

Time Complexity: O(n)
Space Complexity: O(n) - for the answer string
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
        int t=sc.nextInt();

        while(t-->0){

            int n=sc.nextInt();

            String ans="";

            String s=sc.next();

            int i=0;

            while(i<n){

                char d=s.charAt(i);

                if(d-'A'==0){
                    ans+="T";
                }
                else if(d-'A'==19){
                    ans+="A";
                }
                else if(d-'C'==4){

                    ans+="C";

                }
                else{
                    ans+="G";
                }
                i=i+1;
            }
            System.out.println(ans);

        }
    }
}