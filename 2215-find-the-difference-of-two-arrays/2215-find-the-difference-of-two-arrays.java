class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set<Integer> ls1 = new HashSet<>();
        Set<Integer> ls2 = new HashSet<>();
        for(int i = 0; i < nums1.length; i++){
            boolean found = false;
            for(int j = 0; j < nums2.length; j++){
                if(nums1[i] == nums2[j]){
                    found = true;
                    break;
                }
            }
            if(!found){
                ls1.add(nums1[i]);
            }
        }
        for(int i = 0; i < nums2.length; i++){
            boolean found = false;
            for(int j = 0; j < nums1.length; j++){
                if(nums2[i] == nums1[j]){
                    found = true;
                    break;
                }
            }
            if(!found){
                ls2.add(nums2[i]);
            }
        }
        List<List<Integer>> res = new ArrayList<>();
        res.add(new ArrayList<>(ls1));
        res.add(new ArrayList<>(ls2));

        return res;
    }
}