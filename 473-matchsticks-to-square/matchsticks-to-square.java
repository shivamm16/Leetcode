class Solution {
    public boolean makesquare(int[] matchsticks) {
        if(matchsticks.length < 4)return false;
        int total =0;
        for(int val : matchsticks)
            total += val;
        
        if(total % 4 != 0)
            return false;
        
        Arrays.sort(matchsticks);
        
        //dfs call
        return solve(matchsticks,new int [4], matchsticks.length-1,total/4);
    }
    
    boolean solve(int[] matchsticks, int [] sum, int index,int target){
        if(index == -1)return true;
        
        for(int i=0;i<4;i++){
            //optimization : if sum[i]==sum[i-1] != target then there is no point of checking for next indexes.
            if((sum[i] + matchsticks[index]>target) || (i>0 && sum[i] == sum[i-1] && sum[i]!=target))continue;
            
            sum[i]+=matchsticks[index];
            
            if(solve(matchsticks,sum,index-1,target))return true;
            sum[i]-= matchsticks[index];
        }
        return false;
    }
}