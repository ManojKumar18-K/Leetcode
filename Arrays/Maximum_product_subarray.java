#OPTIMAL
class Solution {
    public int maxProduct(int[] nums) {
        int pre=1;
        int suf=1;
        int maxi=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            if(pre==0) pre=1;
            if(suf==0) suf=1;
            pre=pre*nums[i];
            suf=suf*nums[nums.length-i-1];
            maxi=Math.max(maxi,Math.max(pre,suf));
        }
        return maxi;
    }
}

#OPTIMAL_KADANES

class Solution {
    public int maxProduct(int[] nums) {
        int max=nums[0],min=nums[0],m=nums[0],temp=0;
        for(int i=1;i<nums.length;i++){
            if(nums[i]>0){
                max=Math.max(nums[i],max*nums[i]);
                min=Math.min(nums[i],min*nums[i]);
            }
            else if(nums[i]==0){
                max=min=0;
            }
            else{
                temp=max;
                max=Math.max(nums[i],min*nums[i]);
                min=Math.min(nums[i],temp*nums[i]);
            }
            m=Math.max(m,max);
        }
        return m;
    }
}
