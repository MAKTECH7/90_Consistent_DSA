class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int right = 0;

        int[] arr = new int[127];

        int maxLeng = 0;

        while(right < s.length())
        {
            char currentChar = s.charAt(right);
            int currentCharAscii = (int) currentChar;

            arr[currentCharAscii] = arr[currentCharAscii] + 1;

            while(arr[currentCharAscii] > 1)
            {
                char leftChar = s.charAt(left);
                int leftCharAscii = (int) leftChar;

                arr[leftCharAscii] = arr[leftCharAscii] - 1;

                left++;
            }

            int currentWindowLeng = right - left + 1;
            maxLeng = Math.max(maxLeng, currentWindowLeng);

            right++;
        }

        return maxLeng;
    
    }
}
