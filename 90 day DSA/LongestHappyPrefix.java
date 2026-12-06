class Solution {
    public String longestPrefix(String s) {
        int[] lpsArr = buildLpsArray(s);

        int length = lpsArr[s.length()-1];

        String str = s.substring(0,length);

        return str;
    }
    public int[] buildLpsArray(String pattern)
    {
        int[] lps  = new int[pattern.length()];
        int leng = 0;
        int i = 1;

        while(i<pattern.length()){
            if(pattern.charAt(i)==pattern.charAt(leng)){
                leng++;
                lps[i] = leng;
                i++;
            }
            else{
                if(leng!=0){
                    leng = lps[leng-1];
                }else{
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

}
