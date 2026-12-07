/*
Problem: 2469. Convert the Temperature
Platform: LeetCode
Problem Link: https://leetcode.com/problems/convert-the-temperature/

Approach:
Convert Celsius into Kelvin and Fahrenheit using the given formulas.
Return both values in an array.

Time Complexity: O(1)
Space Complexity: O(1)
*/

class Solution {
    public double[] convertTemperature(double celsius) {

        double ftemp = celsius + 273.15;
        double ttemp = celsius * 1.80 + 32.00;

        return new double[]{ftemp, ttemp};
    }
}