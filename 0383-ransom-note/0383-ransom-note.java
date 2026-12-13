class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] freq1 = new int[52];
        int[] freq2 = new int[52];
        for(int i = 0; i < ransomNote.length(); i++){
            freq1[ransomNote.charAt(i) - 'a']++;
        }
        for(int i = 0; i < magazine.length(); i++){
            freq2[magazine.charAt(i) - 'a']++;
        }
        for(int i = 0; i < 52; i++){
            if(freq1[i] > freq2[i]){
                return false;
            }
        }
        return true;
    }
}