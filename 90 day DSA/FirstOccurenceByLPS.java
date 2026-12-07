
class Solution {

    // Find the first occurrence of pattern in text
    public int strStr(String text, String pattern) {

        int[] lpsArr = buildLpsArray(pattern);

        int i = 0;
        int j = 0;

        while (i < text.length()) {

            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;

                if (j == pattern.length()) {
                    return i - j;
                }
            }
            else {
                if (j != 0) {
                    j = lpsArr[j - 1];
                }
                else {
                    i++;
                }
            }
        }

        return -1;
    }


    // Longest Happy Prefix
    public String longestPrefix(String s) {

        int[] lpsArr = buildLpsArray(s);

        int length = lpsArr[s.length() - 1];

        return s.substring(0, length);
    }


    // Common LPS Array Builder
    public int[] buildLpsArray(String pattern) {

        int[] lps = new int[pattern.length()];

        int len = 0;
        int i = 1;

        while (i < pattern.length()) {

            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            }
            else {

                if (len != 0) {
                    len = lps[len - 1];
                }
                else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        return lps;
    }
}
