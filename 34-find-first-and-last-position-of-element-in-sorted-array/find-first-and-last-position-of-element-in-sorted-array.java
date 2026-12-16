class Solution {
    public int[] searchRange(int[] nums, int target) {

        int[] ans = {-1,-1};
        int high = nums.length-1;
        int low = 0;

        while(low<=high){
            int mid = low+(high-low)/2;

            if(nums[mid]>=target){
                ans[0]=mid;
                high=mid-1;
            }
            else if(nums[mid]<=target){
                low=mid+1;
            }

        }

        if(ans[0]==-1 || nums[ans[0]] != target){return new int[]{-1,-1};}
        ans[1] = nums.length - 1;

        high = nums.length-1;
        low = 0;

        while(low<=high){ 
            int mid = low+(high-low)/2;

            if(nums[mid]>target){
                ans[1]=mid-1;
                high=mid-1;
            }
            else if(nums[mid]<=target){
                low=mid+1;
            }

        }

        return ans;
        
    }
}