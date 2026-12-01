class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n=cardPoints.length;
        int len=n-k;
        int left=0;
        int minSum=Integer.MAX_VALUE;
        int sum=0;
        int totalSum=0;
        for(int i:cardPoints){
            totalSum+=i;
        }
        for(int right=0;right<n;right++){
            sum+=cardPoints[right];
            if(right-left+1==len){
                minSum=Math.min(minSum,sum);
                sum-=cardPoints[left++];
            }
        }
        if(minSum==Integer.MAX_VALUE){
            return totalSum;
        }
        else{
            return totalSum-minSum;
        }
    }
}