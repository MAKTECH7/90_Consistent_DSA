class Solution {
    public boolean rotateString(String s, String goal) {
        return s.length() == goal.length() && (s+s).contains(goal);
        // if (s.length() != goal.length()) return false;
        // return (s + s).contains(goal);
    }
}
