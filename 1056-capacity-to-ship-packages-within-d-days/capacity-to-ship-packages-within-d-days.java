class Solution {
    public int shipWithinDays(int[] weights, int days) {

        int max = Integer.MIN_VALUE;
        int weightTotal = 0;
        
        for (int i = 0; i<weights.length; i++){
            max = Math.max(max,weights[i]);
            weightTotal = weightTotal + weights[i];
        }

        if(days==1){
            return weightTotal;
        }

        int low = max;
        int high = weightTotal;
        int leastAns  = 0;

        while(low<=high){
            int mid = low + (high-low)/2;
            int count =1;
            int capacity = 0;


                for (int i = 0; i<weights.length; i++){

                    int temp = capacity+weights[i];

                    if(temp>mid){
                        count++;
                        capacity=weights[i];
                        continue; 
                    }
                    capacity+=weights[i];

                }

                if(count<=days){
                    high = mid-1;
                    leastAns = mid;
                }
                else{
                    low=mid+1;
                }

        }

        return leastAns;


        
    }

}