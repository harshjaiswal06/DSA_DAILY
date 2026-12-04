/*
Problem: Replace all 0's with 5
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/replace-all-0s-with-5/1

Approach:
Handle the special case when n is 0 by returning 5.

Calculate the number of digits and initialize place value m = 1.
Extract each digit using n % 10.

If the digit is 0, replace it with 5.
Otherwise, keep the original digit.

Build the resulting number using place values and return it.

Time Complexity: O(log n) - processes each digit once.
Space Complexity: O(1)
*/

class Solution {
    public int convertFive(int n) {
        // code here

        if(n==0)return 5;
        int p=(int)Math.log10(n)+1;

        int l=(int)Math.pow(10,p);

        int m=1;

        int num=0;

        while(n>0 && m<=l){

            int d=n%10;

            if(d==0){
                num=((d+5)*m)+num;
            }
            else{
                num=(d*m)+num;
            }
            m=m*10;
            n=n/10;
        }

        return num;
    }
}