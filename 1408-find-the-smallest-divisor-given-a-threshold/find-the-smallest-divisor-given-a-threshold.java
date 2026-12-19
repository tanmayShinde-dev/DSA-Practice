class Solution {
    public int smallestDivisor(int[] nums, int threshold) {

        int low = 1;
        int max = 0;

        for(int i = 0; i < nums.length; i++){
            max = Math.max(max, nums[i]);
        }

        int high = max;
        int divisor = -1;
        
        while(low<=high){
            int mid = low+(high-low)/2;

            float sum = 0;

            for(int i=0; i<nums.length; i++){
                sum = sum+(int)Math.ceil((double)nums[i]/mid);
            }
            
            if(sum>threshold){
                low = mid+1;
            }
            else{
                high=mid-1;
                divisor=mid;
            }
        }
        return divisor;
        
    }
}