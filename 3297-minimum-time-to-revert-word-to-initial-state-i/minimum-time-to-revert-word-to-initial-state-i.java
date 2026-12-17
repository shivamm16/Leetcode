class Solution {
    public int minimumTimeToInitialState(String word, int k) {
        int count = 1;
        int n = word.length();
        for (int i = k; i < n; i= i+k) {
            boolean isPrefixFound = checkSuffixPrefixEquality(word, i);
            if (isPrefixFound) {
                break;
            }
            count++;

        }

        return count;

    }

    boolean checkSuffixPrefixEquality(String word, int fromIndex) {
        int n = word.length();
        int i = 0;
        int j = fromIndex;
        while (i < n && j < n) {
            if (word.charAt(i) != word.charAt(j)) {
                return false;
            }

            i++;
            j++;

        }

        return true;

    }
}