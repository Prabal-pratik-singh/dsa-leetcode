class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int max = 0;
        HashSet<Character> set =  new HashSet<>();
        for(int r = 0 ;r<s.length();r++){
            char c = s.charAt(r);
            while(set.contains(c)){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(c);
            int length = r-left+1;
            max = Math.max(length,max);
        }
        return max;
        
    }
}