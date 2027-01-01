class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int n = weights.length;
        int low = 0;
        int high = 0;
      for(int i = 0;i<n;i++){
        low = Math.max(low , weights[i]);
        high += weights[i];
      }
      while(low < high){
        int mid = (low + high)/2;
        int daysneeded = 1;
        int sum = 0;
        for(int i = 0;i<n;i++){
            if(sum + weights[i] <= mid){
                sum += weights[i];
            }
            else{
                daysneeded++;
                sum = weights[i];
            }
        }
        if(daysneeded <= days){
            high = mid;
        }
        else  {
            low = mid + 1;
        }
      }
      return low;
    }
}