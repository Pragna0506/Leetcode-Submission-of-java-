class Solution {
    public boolean isPrefixString(String s, String[] words) {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {

            result.append(words[i]);

            if (result.toString().equals(s)) {
                return true;
            }

            // If result becomes longer than s
            if (result.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}
