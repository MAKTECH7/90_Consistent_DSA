class Solution {
    public int uniqueMorseRepresentations(String[] words) {
    String[] morse = {
    ".-", "-...", "-.-.", "-..", ".", "..-.", "--.",
    "....", "..", ".---", "-.-", ".-..", "--", "-.",
    "---", ".--.", "--.-", ".-.", "...", "-", "..-",
    "...-", ".--", "-..-", "-.--", "--.."
    };

    HashSet<String> set = new HashSet<>();
     
    for(String str:words){
        StringBuilder sb = new StringBuilder();
        for(int j = 0;  j<str.length(); j++){
            char ch = str.charAt(j);
            int index = ch - 'a';
            sb.append(morse[index]);

        }
            set.add(sb.toString());
        
     }
     return set.size();
    }
}
