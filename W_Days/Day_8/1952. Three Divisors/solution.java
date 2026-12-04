/*
Problem: 1952. Three Divisors
Platform: LeetCode
Problem Link: https://leetcode.com/problems/three-divisors/

Approach:
Count the number of divisors of n.

For every number from 1 to n, check whether it divides n.
If the divisor count becomes greater than 3, return false immediately.

If the total number of divisors is exactly 3, return true.
Otherwise, return false.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public boolean isThree(int n) {

        int count=0;

        for(int i=1;i<=n;i++){

            if(n%i==0){
                count++;
            }

            if(count>3){
                return false;
            }
        }

        if(count==3)return true;

        else return false;    
    }

}