class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        char l = letters[0], h = letters[letters.length - 1];
        if (target >= h || target < l) return l;
        int l1 = 0, h1 = letters.length - 1;
        while (l1 <= h1) {
            int m = (l1 + h1) / 2;
            if (letters[m] > target && letters[m - 1] <= target) return letters[m];
            if (letters[m] <= target && letters[m + 1] > target) return letters[m + 1];
            if (letters[m] > target) h1 = m - 1;
            else l1 = m + 1;
        }
        return 'a';
    }
}