class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        //max elm
        int max = 0;
        for(int i=0; i<piles.length; i++){
            if(piles[i]>max){
                max=piles[i];
            }
        }


        int high = max;
        int low = 1;
        int ans =  0;
        

        while(low<=high){
            int mid = low+(high-low)/2;                    //[30,11,23,4,20] h=5
            
            long sum = 0;
            for(int i=0; i<piles.length; i++){
                sum += Math.ceil((double)piles[i]/mid);
            }

            if(sum<=h){
                high  = mid-1;
                ans = mid;
            }
            else{
                low  = mid+1;
            }
        }

        return ans;
        
    }
}