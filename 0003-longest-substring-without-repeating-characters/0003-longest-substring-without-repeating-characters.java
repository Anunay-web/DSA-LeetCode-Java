class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> hs = new HashSet<>();
        int left=0;
        int maxlen = 0;
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            while(hs.contains(ch)){
                hs.remove(s.charAt(left));
                left++;
            }
            hs.add(ch);
            maxlen = Math.max(maxlen, i-left+1);
        }
        return maxlen;
        }
        
    }