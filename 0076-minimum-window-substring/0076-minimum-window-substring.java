class Solution {
    public String minWindow(String s, String t) {
        int m = s.length();
        int n = t.length();
        int[] freq = new int[128];
        for(int i = 0; i < n; i++){
            freq[t.charAt(i)]++;
        }
        int count = 0;
        int r = 0;
        int l = 0;
        int start = -1;
        int minLength = Integer.MAX_VALUE;
        while(r < m){
            if(freq[s.charAt(r)] > 0){
                count++;
            }
            freq[s.charAt(r)]--;
            while(count == n){
                if(r - l + 1 < minLength){
                    minLength = r - l + 1;
                    start = l;
                }
                freq[s.charAt(l)]++;
                if(freq[s.charAt(l)] > 0){
                    count--;
                }
                l++;
            }
            r++;
        }
        return start == -1 ? "" : s.substring(start, start + minLength);
    }
}