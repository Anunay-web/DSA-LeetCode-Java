class Solution {
    public int minDeletion(String s, int k) {
        if(k > s.length()){
            return 0;
        }
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }
        if(map.size() <= k){
            return 0;
        }
        ArrayList<Integer> freq = new ArrayList<>(map.values());
        Collections.sort(freq);
        int dis = map.size() - k;
        int ans = 0;
        for(int i = 0; i < dis; i++){
            ans += freq.get(i);
        }
        
        return ans;
    }
}