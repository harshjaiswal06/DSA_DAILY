/*
Problem: 605. Can Place Flowers
Platform: LeetCode
Problem Link: https://leetcode.com/problems/can-place-flowers/

Approach:
Traverse the flowerbed and check whether the current position
and its adjacent positions are empty.
If a flower can be planted, update the position to 1
and decrement n.

Handle the first and last positions separately.

Time Complexity: O(n) where n is the flowerbed length
Space Complexity: O(1)
*/

class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {

        if (n == 0) return true;

        if (flowerbed.length < 2) {
            if (flowerbed[0] == 0) {
                return true;
            }
            else {
                return false;
            }
        }

        for (int i = 0; i < flowerbed.length; i++) {

            if (n == 0) {
                break;
            }

            else if (i == 0 && flowerbed[i] == 0 && flowerbed[i + 1] == 0) {
                flowerbed[i] = 1;
                n--;
            }
            else if (i == flowerbed.length - 1 && flowerbed[i] == 0 && flowerbed[i - 1] == 0) {
                flowerbed[i] = 1;
                n--;
            }
            else {
                if (i != 0 && i != flowerbed.length - 1 && flowerbed[i - 1] == 0 && flowerbed[i] == 0 && flowerbed[i + 1] == 0) {
                    n--;
                    flowerbed[i] = 1;
                }
            }
        }

        if (n == 0) {
            return true;
        }
        else {
            return false;
        }
    }
}