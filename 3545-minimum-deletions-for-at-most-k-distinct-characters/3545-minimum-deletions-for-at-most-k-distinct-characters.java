import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {

        // Frequency array for lowercase English letters
        int[] freq = new int[26];

        // Count occurrences of each character
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Store frequencies of characters that are present
        ArrayList<Integer> list = new ArrayList<>();

        for (int count : freq) {
            if (count > 0) {
                list.add(count);
            }
        }

        // Number of distinct characters
        int distinct = list.size();

        // No deletion needed if distinct characters <= k
        if (distinct <= k) {
            return 0;
        }

        // Sort frequencies from smallest to largest
        Collections.sort(list);

        int deletions = 0;

        // Remove all occurrences of the least frequent characters
        int removeCount = distinct - k;

        for (int i = 0; i < removeCount; i++) {
            deletions += list.get(i);
        }

        return deletions;
    }
}