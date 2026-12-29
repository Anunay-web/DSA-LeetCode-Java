class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n+1];

        for(int i=0; i<n; i++){
            if(lights[i] > 0){
                int l = Math.max(0, i-lights[i]);
                int r = Math.min(n-1, i+lights[i]);
                diff[l]++;
                diff[r + 1]--;    
            }
        }
        boolean[] covered = new boolean[n];

        int cur = 0;
        for(int i=0; i<n; i++){
            cur += diff[i];
            covered[i] = cur > 0;
        }

        int res = 0;
        int i = 0;
        while(i<n){
            if(covered[i]){
                i++;
                continue;
            }
            int len = 0;
            while(i<n && !covered[i]){
                len++;
                i++;
            }
            res += (len + 2) / 3;
        }
        return res;
        
    }
}