class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        if(k < 0 || k > n){
            return -1;
        }
        int score = 0;
        if(k == n){
            for(int val : cardPoints){
                score += val;
            }
            return score;
        }
        int currentScore = 0;
        for(int i = 0; i < k; i++){
            currentScore += cardPoints[i];
        }
        int max = currentScore;
        int right = n - 1;
        for(int left = k - 1; left >= 0; left--){
            currentScore -= cardPoints[left];
            currentScore += cardPoints[right];
            right--;
            max = Math.max(max, currentScore);
        }
        return max;
    }
}