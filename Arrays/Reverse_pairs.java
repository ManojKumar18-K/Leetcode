class Solution {
    public int reversePairs(int[] nums) {
        int low=0;
        int high=nums.length-1;
        return mergesort(nums,low,high);
    }
    public static int mergesort(int[]nums,int low,int high){
        int cnt=0;
        if(low>=high) return 0;
        int mid=(low+high)/2;
        cnt+=mergesort(nums,low,mid);
        cnt+=mergesort(nums,mid+1,high);
        cnt+=countPairs(nums,low,mid,high);
        merge(nums,low,mid,high);
        return cnt;
    }
    public static void merge(int[]nums,int low,int mid,int high){
        int left=low;
        int right=mid+1;
        int i=0;
        int temp[]=new int[high-low+1];
        while(left<=mid && right<=high){
            if(nums[left]<=nums[right]){
                temp[i]=nums[left];
                i++;
                left++;
            }
            else{
                temp[i]=nums[right];
                i++;
                right++;
            }
        }
        while(left<=mid){
            temp[i]=nums[left];
            i++;
            left++;
        }
        while(right<=high){
            temp[i]=nums[right];
            i++;
            right++;
        }
        for(int j=0;j<temp.length;j++){
            nums[low+j]=temp[j];
        }
    }
    public static int countPairs(int[] nums,int low,int mid,int high){
        int cnt=0;
        int right=mid+1;
        for(int i=low;i<=mid;i++){
            while(right<=high && (long)nums[i]>2L*nums[right]){
                right++;
            }
            cnt+=(right-(mid+1));
        }
        return cnt;
    }
}
