class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int sum = 0;
        int minimumLength = Integer.MAX_VALUE;
        int left =0;
        for(int right = 0;right < n;right++){
            sum +=nums[right];
            while(sum >= target){
                minimumLength = Math.min(minimumLength,right - left + 1);
                sum  -=nums[left];
                left++;
            }
        }
        return minimumLength == Integer.MAX_VALUE ? 0 :minimumLength;
        
    }
}