class Solution {
    public int firstMatchingIndex(String s) {
        int l = 0;
        int r = s.length() - 1;
        for(int i=0; i<s.length()/2 + 1; i++){
            if(s.charAt(i) == s.charAt(r-i)) return i;
        }
        return -1;
    }
}