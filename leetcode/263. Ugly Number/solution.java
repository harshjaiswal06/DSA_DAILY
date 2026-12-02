/*
Problem: 263. Ugly Number
Platform: LeetCode
Problem Link: https://leetcode.com/problems/ugly-number/

Approach:
An ugly number is a positive number whose prime factors are only 2, 3, and 5.

Start checking divisibility with 5, then 3, and finally 2.
If the number is divisible, divide it by that factor.
If it cannot be divided by any of these factors and is still greater than 1,
return false.

If the number becomes 1, return true.

Time Complexity: O(log n)
Space Complexity: O(1)
*/

class Solution {
    public boolean isUgly(int n) {

        if(n<=0)return false;

        if(n==1)return true;

        int a=2;
        int b=3;
        int c=5;

        int i=c;

        while(n>1){

            if((n%i)==0){
                n=n/i;
            }
            else if(i==5){
                i=b;
            }
            else if(i==3){ 
                i=a;
            }
            else{
                return false;
            }

        }

        return true;
    }
}