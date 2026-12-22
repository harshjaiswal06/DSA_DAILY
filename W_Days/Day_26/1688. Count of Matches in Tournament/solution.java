/*
Problem: 1688. Count of Matches in Tournament
Platform: LeetCode
Problem Link: https://leetcode.com/problems/count-of-matches-in-tournament/

Approach:
Simulate each tournament round.
In every round, n / 2 matches are played.
If n is even, half of the teams advance.
If n is odd, one team gets a bye and the remaining teams are paired.
Continue until only one team remains.
Add the matches played in each round to the total count.

Time Complexity: O(log n)
Space Complexity: O(1)
*/

class Solution {
    public int numberOfMatches(int n) {
        int ccount = 0;

        while (n > 1) {
            int y = n / 2;

            if (n % 2 == 0) {
                n = n / 2;
            } else {
                n = ((n - 1) / 2) + 1;
            }

            ccount += y;
            System.out.println(y);
        }

        return ccount;
    }
}