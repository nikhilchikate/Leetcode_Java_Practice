/*
You are given a string s consisting of lowercase English letters, and an integer k.

Your task is to delete some (possibly none) of the characters in the string so that the number of distinct characters in the resulting string is at most k.

Return the minimum number of deletions required to achieve this.

 

Example 1:

Input: s = "abc", k = 2

Output: 1

Explanation:

s has three distinct characters: 'a', 'b' and 'c', each with a frequency of 1.
Since we can have at most k = 2 distinct characters, remove all occurrences of any one character from the string.
For example, removing all occurrences of 'c' results in at most k distinct characters. Thus, the answer is 1.
Example 2:

Input: s = "aabb", k = 2

Output: 0

Explanation:

s has two distinct characters ('a' and 'b') with frequencies of 2 and 2, respectively.
Since we can have at most k = 2 distinct characters, no deletions are required. Thus, the answer is 0.
Example 3:

Input: s = "yyyzz", k = 1

Output: 2

Explanation:

s has two distinct characters ('y' and 'z') with frequencies of 3 and 2, respectively.
Since we can have at most k = 1 distinct character, remove all occurrences of any one character from the string.
Removing all 'z' results in at most k distinct characters. Thus, the answer is 2.
 

Constraints:

1 <= s.length <= 16
1 <= k <= 16
s consists only of lowercase English letters.
*/


class Solution {
    public int minDeletion(String s, int k) {
        int[] arr = new int[26];
        int distinct = 0;

        for (int i = 0; i < s.length(); i++) {
            int x = s.charAt(i) - 'a';
            if (arr[x] == 0) 
                distinct++;
            arr[x]++;
        }

        if (distinct == k) 
            return 0;

        int count = 0;

        while (distinct > k) {
            int min = Integer.MAX_VALUE;
            int pos = 0;

            for (int i = 0; i < 26; i++) {
                if (arr[i] != 0 && min > arr[i]) {
                    min = arr[i];
                    pos = i;
                }
            }

            count += arr[pos];
            arr[pos] = 0;
            distinct--;
        }

        return count;
    }
}