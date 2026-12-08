class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        HashSet<Integer> hs = new HashSet<>();
        long sum = 0;
        long max = 0;
        int l = 0;
        for(int i = 0; i < nums.length; i++){
            while(hs.contains(nums[i])){
                hs.remove(nums[l]);
                sum -= nums[l];
                l++;
            }
            hs.add(nums[i]);
            sum += nums[i];
            if((i - l + 1) % k == 0){
                max = Math.max(max, sum);
                hs.remove(nums[l]);
                sum -= nums[l];
                l++;
            }
        }
        return max;
    }
}