class Solution {
    public long appealSum(String s) {

        // Store the last occurrence of each character
        int[] last = new int[26];

        // Initialize all positions to -1
        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        long total = 0;

        // Appeal of substrings ending at the current index
        long current = 0;

        // Traverse each character in the string
        for (int i = 0; i < s.length(); i++) {

            // Get the character index (a = 0, b = 1, ...)
            int ch = s.charAt(i) - 'a';

            // Add the number of new substrings that gain this character
            current += i - last[ch];

            // Update the last occurrence of this character
            last[ch] = i;

            // Add the appeal of all substrings ending at this position
            total += current;
        }

        return total;
    }
}