class Solution {
    public String triangleType(int[] nums) {
        int a = nums[0], b = nums[1], c = nums[2];
        
        // 1. Triangle Inequality Theorem: sum of any two sides must exceed the third
        if (a + b <= c || a + c <= b || b + c <= a) {
            return "none";
        }
        
        // 2. Check side equality
        if (a == b && b == c) {
            return "equilateral";
        }
        if (a == b || b == c || a == c) {
            return "isosceles";
        }
        
        return "scalene";

    }
}