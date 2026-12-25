/*
There is a room with n bulbs labeled from 1 to n that all are turned on initially, and four buttons on the wall. Each of the four buttons has a different functionality where:

Button 1: Flips the status of all the bulbs.
Button 2: Flips the status of all the bulbs with even labels (i.e., 2, 4, ...).
Button 3: Flips the status of all the bulbs with odd labels (i.e., 1, 3, ...).
Button 4: Flips the status of all the bulbs with a label j = 3k + 1 where k = 0, 1, 2, ... (i.e., 1, 4, 7, 10, ...).
You must make exactly presses button presses in total. For each press, you may pick any of the four buttons to press.

Given the two integers n and presses, return the number of different possible statuses after performing all presses button presses.

 

Example 1:

Input: n = 1, presses = 1
Output: 2
Explanation: Status can be:
- [off] by pressing button 1
- [on] by pressing button 2
Example 2:

Input: n = 2, presses = 1
Output: 3
Explanation: Status can be:
- [off, off] by pressing button 1
- [on, off] by pressing button 2
- [off, on] by pressing button 3
Example 3:

Input: n = 3, presses = 1
Output: 4
Explanation: Status can be:
- [off, off, off] by pressing button 1
- [on, off, on] by pressing button 2
- [off, on, off] by pressing button 3
- [off, on, on] by pressing button 4
 

Constraints:

1 <= n <= 1000
0 <= presses <= 1000
*/

class Solution {
    private static final int[] BUTTON_MASKS = {
        0b111111, // Flip every bulb.
        0b010101, // Flip even-numbered bulbs.
        0b101010, // Flip odd-numbered bulbs.
        0b001001  // Flip bulbs numbered 1 mod 3.
    };

    public int flipLights(int n, int presses) {
        int relevantBulbs = Math.min(n, 6);
        int activeBulbs = (1 << relevantBulbs) - 1;
        boolean[] seenStates = new boolean[1 << 6];
        int distinctStates = 0;

        for (int buttonParity = 0; buttonParity < (1 << 4); buttonParity++) {
            int minimumPresses = Integer.bitCount(buttonParity);
            if (presses < minimumPresses
                    || (presses - minimumPresses) % 2 != 0) {
                continue;
            }

            int state = activeBulbs;
            for (int button = 0; button < BUTTON_MASKS.length; button++) {
                if ((buttonParity & (1 << button)) != 0) {
                    state ^= BUTTON_MASKS[button] & activeBulbs;
                }
            }

            if (!seenStates[state]) {
                seenStates[state] = true;
                distinctStates++;
            }
        }

        return distinctStates;
    }
}