class Solution {
    public int characterReplacement(String s, int k) {
        int l = 0;
        int r = 0;
        int maxf = 0;
        int maxLen = 0;
        int[] freq = new int[26];
        if(k == s.length()){
            return s.length();
        }
        while(r < s.length()){
            freq[s.charAt(r) - 'A']++;
            maxf = Math.max(maxf, freq[s.charAt(r) - 'A']);
            while(r - l + 1 - maxf > k){
                freq[s.charAt(l) - 'A']--;
                l++;
            }
            if(r - l + 1 - maxf <= k){
                maxLen = Math.max(maxLen, r - l + 1);
            }
            r++;
        }
        return maxLen;
    }
}