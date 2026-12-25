import java.util.HashMap;

class Solution {
    public boolean isIsomorphic(String s, String t) {

        // Store mappings from s to t
        HashMap<Character, Character> mapST = new HashMap<>();

        // Store mappings from t to s
        HashMap<Character, Character> mapTS = new HashMap<>();

        // Check each character
        for (int i = 0; i < s.length(); i++) {

            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);

            // Check if ch1 already has a mapping
            if (mapST.containsKey(ch1)) {

                // Existing mapping must match ch2
                if (mapST.get(ch1) != ch2) {
                    return false;
                }
            } else {
                mapST.put(ch1, ch2);
            }

            // Check reverse mapping
            if (mapTS.containsKey(ch2)) {

                // Existing reverse mapping must match ch1
                if (mapTS.get(ch2) != ch1) {
                    return false;
                }
            } else {
                mapTS.put(ch2, ch1);
            }
        }

        // All mappings are valid
        return true;
    }
}