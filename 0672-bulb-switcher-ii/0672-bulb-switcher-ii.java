import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {

        // Only the first 6 bulbs are needed to identify all unique patterns
        n = Math.min(n, 6);

        // Store all possible bulb configurations
        Set<Integer> current = new HashSet<>();

        // Initially, all bulbs are ON
        int initial = (1 << n) - 1;
        current.add(initial);

        // Repeat for exactly 'presses' button presses
        for (int p = 0; p < presses; p++) {

            Set<Integer> next = new HashSet<>();

            // Try all possible current configurations
            for (int state : current) {

                // Button 1: Flip all bulbs
                next.add(state ^ ((1 << n) - 1));

                // Button 2: Flip even-positioned bulbs
                int evenMask = 0;
                for (int i = 1; i < n; i += 2) {
                    evenMask |= (1 << i);
                }
                next.add(state ^ evenMask);

                // Button 3: Flip odd-positioned bulbs
                int oddMask = 0;
                for (int i = 0; i < n; i += 2) {
                    oddMask |= (1 << i);
                }
                next.add(state ^ oddMask);

                // Button 4: Flip bulbs at positions 1, 4, 7, 10...
                int thirdMask = 0;
                for (int i = 0; i < n; i += 3) {
                    thirdMask |= (1 << i);
                }
                next.add(state ^ thirdMask);
            }

            // Update configurations for the next press
            current = next;
        }

        // Number of different possible configurations
        return current.size();
    }
}