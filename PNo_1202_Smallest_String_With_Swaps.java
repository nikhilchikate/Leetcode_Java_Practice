/*
You are given a string s, and an array of pairs of indices in the string pairs where pairs[i] = [a, b] indicates 2 indices(0-indexed) of the string.

You can swap the characters at any pair of indices in the given pairs any number of times.

Return the lexicographically smallest string that s can be changed to after using the swaps.

 

Example 1:

Input: s = "dcab", pairs = [[0,3],[1,2]]
Output: "bacd"
Explaination: 
Swap s[0] and s[3], s = "bcad"
Swap s[1] and s[2], s = "bacd"
Example 2:

Input: s = "dcab", pairs = [[0,3],[1,2],[0,2]]
Output: "abcd"
Explaination: 
Swap s[0] and s[3], s = "bcad"
Swap s[0] and s[2], s = "acbd"
Swap s[1] and s[2], s = "abcd"
Example 3:

Input: s = "cba", pairs = [[0,1],[1,2]]
Output: "abc"
Explaination: 
Swap s[0] and s[1], s = "bca"
Swap s[1] and s[2], s = "bac"
Swap s[0] and s[1], s = "abc"
 

Constraints:

1 <= s.length <= 10^5
0 <= pairs.length <= 10^5
0 <= pairs[i][0], pairs[i][1] < s.length
s only contains lower case English letters.
*/

class Solution {
    private int[][] aux;
    private int[] array;
    private int[] size;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        aux = new int[n][];
        array = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = i;
            size[i] = 1;
        }
        char[] str = s.toCharArray();
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }
        for (int i = 0; i < n; i++) {
            int root = root(i);
            if (aux[root] == null)
                aux[root] = new int[26];
            aux[root][str[i] - 'a']++;
        }
        for (int i = 0; i < n; i++) {
            int root = root(i);
            int index = 0;
            while (aux[root][index] == 0)
                index++;
            aux[root][index]--;
            str[i] = (char) (index + 'a');
        }
        return new String(str);
    }

    private boolean connected(int p, int q) {
        return root(p) == root(q);
    }

    private int root(int node) {
        while (node != array[node]) {
            array[node] = array[array[node]]; // Path compression
            node = array[node];
        }
        return node;
    }

    private void union(int p, int q) {
        int rootP = root(p);
        int rootQ = root(q);
        if (rootP != rootQ) {
            if (size[rootP] > size[rootQ]) {
                array[rootP] = rootQ;
            } else if (size[rootP] < size[rootQ]) {
                array[rootQ] = rootP;
            } else {
                array[rootP] = rootQ;
                size[rootQ]++;
            }
        }
    }
}