class Solution {
    public boolean makesquare(int[] matchsticks) {
        
        Arrays.sort(matchsticks);
        int len=matchsticks.length;
        int left=0;
        int right=len-1;
        while(left<right){
            int temp=matchsticks[right];
        matchsticks[right]=matchsticks[left];
        matchsticks[left]=temp;
        left++;
        right--;
        }
        int totalSum=0;
        for(int i:matchsticks){
            totalSum+=i;
        }
        if(totalSum%4!=0){
            return false;
        }
        int targetSum=totalSum/4;
        boolean visited[]=new boolean[len];
        return helper(matchsticks,0,0,targetSum,1,visited);
    }
    boolean helper(int []matchsticks,int idx,int sum,int targetSum, int side,boolean visited[]){
        if(sum>targetSum){
            return false;
        }
        if(sum==targetSum){
            
            return helper(matchsticks,0,0,targetSum,side+1,visited);
        }
        if(side==4){
            return true;
        }
        int n=matchsticks.length;
        for(int i=idx;i<n;i++){
            if(!visited[i]){
            sum+=matchsticks[i];
            visited[i]=true;
            if(helper(matchsticks,i+1,sum,targetSum,side,visited)){
                return true;
            }
            visited[i]=false;
            sum-=matchsticks[i];
            //here i+1 so that i lands at the last same element and for loop then moves it to another element.
            while(i+1<n && matchsticks[i]==matchsticks[i+1]){
                i++;
            }
            }
            

        }
        return false;
    }
}