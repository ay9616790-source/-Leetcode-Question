class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;

        for (int j = 0; j < words.length; j++) {

            if (i + words[j].length() > s.length()) {
                return false;
            }

            if (s.substring(i, i + words[j].length()).equals(words[j])) {
                i += words[j].length();
            } else {
                return false;
            }

            if (i == s.length()) {
                return true;
            }
        }

        return false;
    }
}