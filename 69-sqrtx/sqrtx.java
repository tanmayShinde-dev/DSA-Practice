class Solution {
    public int mySqrt(int x) {
        
        int high = x;
        int low = 1;
        int ans = 0;

        while(low<=high){
            int mid =low+(high-low)/2;
            long square = (long)mid*(long)mid;
            
            if(square<=x){                       //1,2,3,4,5,6,7,8,9               
                ans=mid;
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }

        return ans;
        
    }
}