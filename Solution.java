class Solution {
    public boolean closeStrings(String word1, String word2) {
        // Strings must be the same length.
        // Operation 1: order of letters does not matter.
        // Operation 2: set of counts must be the same.
        if (word1.length() != word2.length()) {
            return false;
        }
        Map<Character, Integer> charCounts1 = new HashMap<>();
        Map<Character, Integer> charCounts2 = new HashMap<>();
        for (int i = 0; i < word1.length(); ++i) {
            charCounts1.merge(word1.charAt(i), 1, (prev, one) -> prev + one);
        }
        for (int i = 0; i < word2.length(); ++i) {
            charCounts2.merge(word2.charAt(i), 1, (prev, one) -> prev + one);
        }
        if (!charCounts1.keySet().equals(charCounts2.keySet())) {
            return false;
        }
        Map<Integer, Integer> countCounts1 = new HashMap<>();
        Map<Integer, Integer> countCounts2 = new HashMap<>();
        for (int count : charCounts1.values()) {
            countCounts1.merge(count, 1, (prev, one) -> prev + one);
        }
        for (int count : charCounts2.values()) {
            countCounts2.merge(count, 1, (prev, one) -> prev + one);
        }
        if (!countCounts1.equals(countCounts2)) {
            return false;
        }
        return true;
    }
}
