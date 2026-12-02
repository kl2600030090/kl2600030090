class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        HashSet < Integer> set = new HashSet <>();
        int n = nums.length;
        long sum =0;
        long Maxsum =0;
        int left =0;
        for(int right =0;right< n;right++){
            while(set.contains(nums[right])){
                set.remove(nums[left]);
                sum -= nums[left];
                left++;
            }
            set.add(nums[right]);
            sum +=nums[right];
            if( right - left +1 == k){
                Maxsum = Math.max(Maxsum,sum);
                set.remove(nums[left]);
                sum -= nums[left];
                left++;
            }
        }
        return Maxsum;

        
       
    }
}