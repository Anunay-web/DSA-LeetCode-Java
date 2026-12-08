class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        if(n < 2){
            if(n == 1){
                return 0;
            }
            else{
                return Math.abs(nums[0] - nums[1]);
            }
        }
        long min = Long.MAX_VALUE;
        long sumr = 0;
        long suml = 0;
        for(int num : nums){
            sumr += num;
        }
        int i = 0;
        int ans = 0;
        while(i < n){
            suml += nums[i];
            sumr -= nums[i];
            long avgl = suml / (i + 1);
            long avgr = (i == n - 1) ? 0 : sumr / (n - i - 1);
            long tAvg = Math.abs(avgl - avgr);
            if(tAvg < min){
                min = tAvg;
                ans = i;
            }
            i++;
        }
        return ans;
    }
}