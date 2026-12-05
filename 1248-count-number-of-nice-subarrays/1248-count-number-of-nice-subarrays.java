class Solution {
    public int numberOfSubarrays(int[] nums, int k){
        return atmost(nums, k) - atmost(nums, k - 1);
    }
    public static int atmost(int[] nums, int limit){
        int odds = 0;
        int l = 0;
        int count = 0;
        for(int r = 0; r < nums.length; r++){
            if(nums[r] % 2 == 1) odds++;
            while(odds > limit){
                if(nums[l] % 2 == 1){
                    odds--;
                }
                l++;
            }
            count += r - l + 1;
        }
        return count;
        
    }
}