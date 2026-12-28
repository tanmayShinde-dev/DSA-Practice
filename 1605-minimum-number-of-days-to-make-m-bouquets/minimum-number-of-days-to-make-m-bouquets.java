class Solution {

    public boolean isPossible(int bloomDay[], int day, int m, int k){

        int count=0;
        int bouquets=0;

        for(int i = 0; i<bloomDay.length; i++){
            if(bloomDay[i]<=day){
                count++;
                if(count==k){
                    bouquets++;
                    count=0;
                }
            }
            else{
                count=0;
            }
        }

        return bouquets>=m;

    }


    public int minDays(int[] bloomDay, int m, int k) {
        
        if((long)m*k > bloomDay.length){
            return -1;
        }

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for(int i=0; i<bloomDay.length; i++){
            min = Math.min(min,bloomDay[i]);
            max = Math.max(max,bloomDay[i]);
        }

        int low=min;
        int high=max;
        int ans=-1;

        while(low<=high){
            int mid = low+(high-low)/2;

            if(isPossible(bloomDay, mid, m, k)){
                ans = mid;
                high = mid-1;
            }
            else{
                low=mid+1;
            }
        }

        return ans;

    }
}