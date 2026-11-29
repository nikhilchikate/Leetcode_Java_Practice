/*
You are given an integer n indicating the number of people in a network. Each person is labeled from 0 to n - 1.

You are also given a 0-indexed 2D integer array restrictions, where restrictions[i] = [xi, yi] means that person xi and person yi cannot become friends, either directly or indirectly through other people.

Initially, no one is friends with each other. You are given a list of friend requests as a 0-indexed 2D integer array requests, where requests[j] = [uj, vj] is a friend request between person uj and person vj.

A friend request is successful if uj and vj can be friends. Each friend request is processed in the given order (i.e., requests[j] occurs before requests[j + 1]), and upon a successful request, uj and vj become direct friends for all future friend requests.

Return a boolean array result, where each result[j] is true if the jth friend request is successful or false if it is not.

Note: If uj and vj are already direct friends, the request is still successful.

 

Example 1:

Input: n = 3, restrictions = [[0,1]], requests = [[0,2],[2,1]]
Output: [true,false]
Explanation:
Request 0: Person 0 and person 2 can be friends, so they become direct friends. 
Request 1: Person 2 and person 1 cannot be friends since person 0 and person 1 would be indirect friends (1--2--0).
Example 2:

Input: n = 3, restrictions = [[0,1]], requests = [[1,2],[0,2]]
Output: [true,false]
Explanation:
Request 0: Person 1 and person 2 can be friends, so they become direct friends.
Request 1: Person 0 and person 2 cannot be friends since person 0 and person 1 would be indirect friends (0--2--1).
Example 3:

Input: n = 5, restrictions = [[0,1],[1,2],[2,3]], requests = [[0,4],[1,2],[3,1],[3,4]]
Output: [true,false,true,false]
Explanation:
Request 0: Person 0 and person 4 can be friends, so they become direct friends.
Request 1: Person 1 and person 2 cannot be friends since they are directly restricted.
Request 2: Person 3 and person 1 can be friends, so they become direct friends.
Request 3: Person 3 and person 4 cannot be friends since person 0 and person 1 would be indirect friends (0--4--3--1).
 

Constraints:

2 <= n <= 1000
0 <= restrictions.length <= 1000
restrictions[i].length == 2
0 <= xi, yi <= n - 1
xi != yi
1 <= requests.length <= 1000
requests[j].length == 2
0 <= uj, vj <= n - 1
uj != vj
*/

class DSU {
    int[] roots;
    int[] ranks;
    BitSet[] restrictions;
    BitSet[] elements;

    public DSU(int n, int[][] res) {
        roots = new int[n];
        ranks = new int[n];
        restrictions = new BitSet[n];
        elements = new BitSet[n];

        for (int i = 0; i < n; i++) {
            roots[i] = i;
            ranks[i] = 1;
            elements[i] = new BitSet(n);
            elements[i].set(i);
            restrictions[i] = new BitSet(n);
        }

        for (int i = 0; i < res.length; i++) {
            int ii = res[i][0], j = res[i][1];

            restrictions[ii].set(j);
            restrictions[j].set(ii);
        } 
    }


    public int find(int i) {
        if (this.roots[i] != i) {
            this.roots[i] = this.find(this.roots[i]);
        }
        return this.roots[i];
    }

    public boolean join(int i, int j) {
        int ri = find(i), rj = find(j);

        if (ri == rj) return true;
        if (this.restrictions[ri].intersects(this.elements[rj])) return false;
        if (this.restrictions[rj].intersects(this.elements[ri])) return false;

        if (this.ranks[ri] < this.ranks[rj]) {
            int temp = ri;
            ri = rj;
            rj = temp;
        }

        this.roots[rj] = ri;
        this.ranks[ri] += this.ranks[rj];
        this.restrictions[ri].or(this.restrictions[rj]);
        this.elements[ri].or(this.elements[rj]);

        return true;
    }

}

class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        boolean[] res = new boolean[requests.length];
        DSU dsu = new DSU(n, restrictions);
        for (int i = 0; i < requests.length; i++) {
            res[i] = dsu.join(requests[i][0], requests[i][1]);
        }

        return res;
    }
}