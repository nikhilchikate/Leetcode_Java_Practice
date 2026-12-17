/*
You are given an integer array nums.

A subarray is arithmetic if the difference between consecutive elements in the subarray is constant.

You can replace at most one element in nums with any integer. Then, you select an arithmetic subarray from nums.

Return an integer denoting the maximum length of the arithmetic subarray you can select.

 

Example 1:

Input: nums = [9,7,5,10,1]

Output: 5

Explanation:

Replace nums[3] = 10 with 3. The array becomes [9, 7, 5, 3, 1].
Select the subarray [9, 7, 5, 3, 1], which is arithmetic because consecutive elements have a common difference of -2.
Example 2:

Input: nums = [1,2,6,7]

Output: 4

Explanation:

Replace nums[0] = 1 with -2. The array becomes [-2, 2, 6, 7].
Select the subarray [-2, 2, 6, 7], which is arithmetic because consecutive elements have a common difference of 4.
 

Constraints:

4 <= nums.length <= 105
1 <= nums[i] <= 105
*/

class Solution {
    public int longestArithmetic(int[] nums) {
        int ans = 0;
        int n = nums.length;
        int i = 1;
        while (true) {
            int start = i - 1;
            int d = nums[i] - nums[i - 1];
            i++;

            while (i < n && nums[i] - nums[i - 1] == d) 
                i++;

            if (start >= 2 && nums[start] - nums[start - 2] == d * 2) 
                ans = Math.max(ans, i - start + 2); 
            else 
                ans = Math.max(ans, i - Math.max(start - 1, 0)); 

            if (i == n) 
                return ans;

            if (i < n - 1 && nums[i + 1] - nums[i - 1] == d * 2) { 
                int j = i + 2;
                while (j < n && nums[j] - nums[j - 1] == d) {
                    j++;
                }
                ans = Math.max(ans, j - start); 
            } else
                ans = Math.max(ans, i - start + 1); 
        }
    }
}