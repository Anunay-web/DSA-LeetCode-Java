class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < bulbs.size(); i++){
            map.put(bulbs.get(i), map.getOrDefault(bulbs.get(i), 0) == 0 ? 1 : 0);
        }
        ArrayList<Integer> ls = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()){
            if(entry.getValue() == 1){
            ls.add(entry.getKey());
            }
        }
        Collections.sort(ls);
        return ls;
}
}