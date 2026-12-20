/*
You are given an integer array nums. The range of a subarray of nums is the difference between the largest and smallest element in the subarray.

Return the sum of all subarray ranges of nums.

A subarray is a contiguous non-empty sequence of elements within an array.

 

Example 1:

Input: nums = [1,2,3]
Output: 4
Explanation: The 6 subarrays of nums are the following:
[1], range = largest - smallest = 1 - 1 = 0 
[2], range = 2 - 2 = 0
[3], range = 3 - 3 = 0
[1,2], range = 2 - 1 = 1
[2,3], range = 3 - 2 = 1
[1,2,3], range = 3 - 1 = 2
So the sum of all ranges is 0 + 0 + 0 + 1 + 1 + 2 = 4.
Example 2:

Input: nums = [1,3,3]
Output: 4
Explanation: The 6 subarrays of nums are the following:
[1], range = largest - smallest = 1 - 1 = 0
[3], range = 3 - 3 = 0
[3], range = 3 - 3 = 0
[1,3], range = 3 - 1 = 2
[3,3], range = 3 - 3 = 0
[1,3,3], range = 3 - 1 = 2
So the sum of all ranges is 0 + 0 + 0 + 2 + 0 + 2 = 4.
Example 3:

Input: nums = [4,-2,-3,4,1]
Output: 59
Explanation: The sum of all subarray ranges of nums is 59.
 

Constraints:

1 <= nums.length <= 1000
-109 <= nums[i] <= 109
 

Follow-up: Could you find a solution with O(n) time complexity?
*/

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long result = 0;

        result += sumContributions(nums, true);
        result -= sumContributions(nums, false);
        return result;
    }

    private long sumContributions(int[] nums, boolean findMax) {
        int n = nums.length;
        int[] previous = new int[n];
        int[] next = new int[n];
        int[] stack = new int[n];
        int size = 0;

        for (int i = 0; i < n; i++) {
            while (size > 0 && isStronger(nums[stack[size - 1]], nums[i], findMax)) {
                size--;
            }
            previous[i] = size == 0 ? -1 : stack[size - 1];
            stack[size++] = i;
        }

        size = 0;
        for (int i = n - 1; i >= 0; i--) {
            while (size > 0 && isStrongerOrEqual(nums[stack[size - 1]], nums[i], findMax)) {
                size--;
            }
            next[i] = size == 0 ? n : stack[size - 1];
            stack[size++] = i;
        }

        long sum = 0;
        for (int i = 0; i < n; i++) {
            long left = i - previous[i];
            long right = next[i] - i;
            sum += (long) nums[i] * left * right;
        }
        return sum;
    }

    private boolean isStronger(int first, int second, boolean findMax) {
        return findMax ? first < second : first > second;
    }

    private boolean isStrongerOrEqual(int first, int second, boolean findMax) {
        return findMax ? first <= second : first >= second;
    }
}