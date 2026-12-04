/*
Problem: Fixed Vowel Permutations
Platform: CodeChef
Problem Link: [Link not verified]

Approach:
Convert the string to lowercase and count the vowels.
Subtract the number of vowels from the total string length to get
the number of consonants.

Calculate the factorial of the number of consonants to find the
number of possible permutations.

Time Complexity: O(n + c) - where c is the number of consonants.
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

        String s=sc.next();

        int count=1;

        int kind=0;

        s=s.toLowerCase();

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='a'||s.charAt(i)=='o'||s.charAt(i)=='i'||s.charAt(i)=='e'||s.charAt(i)=='u'){
                kind++;
            }
        }

        int n=s.length()-kind;

        while(n!=0){
            count*=n;
            n--;

        }

        System.out.println(count);


    }
}