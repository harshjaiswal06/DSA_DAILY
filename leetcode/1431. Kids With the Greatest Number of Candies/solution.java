/*
Problem: 1431. Kids With the Greatest Number of Candies
Platform: LeetCode
Problem Link: https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/

Approach:
Find the maximum number of candies among all kids.
For each kid, check whether adding extraCandies makes their
candy count greater than or equal to the maximum.
Add true or false to the result list accordingly.
Return the result list.

Time Complexity: O(n)
Space Complexity: O(n)
*/

class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> arr = new ArrayList<>();

        int max = Integer.MIN_VALUE;

        for (int c : candies) {
            max = Math.max(c, max);
        }

        for (int c : candies) {
            if (c + extraCandies >= max) {
                arr.add(true);
            } else {
                arr.add(false);
            }
        }

        return arr;
    }
}