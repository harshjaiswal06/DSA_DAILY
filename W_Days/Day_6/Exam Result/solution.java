/*
Problem: Exam Result
Platform: CodeChef

Approach:
Check whether all three subjects have at least 35 marks.

If every subject has at least 35 marks, calculate the total.
If the total is at least 120, print "PASS".
Otherwise, print "FAIL".

If any subject has less than 35 marks, print "FAIL".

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

        Scanner sc=new Scanner(System.in);

        int a=sc.nextInt();

        int b=sc.nextInt();

        int c=sc.nextInt();

        int count=35;

        if(a>=count && b>=count && c>=count){

            if(a+b+c>=120){
                System.out.println("PASS");
            }
            else{
                System.out.println("FAIL");
            }
        }
        else{
            System.out.println("FAIL");
        }

    }
}