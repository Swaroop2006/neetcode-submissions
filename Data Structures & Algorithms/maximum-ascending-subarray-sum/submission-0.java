class Solution {
    public int maxAscendingSum(int[] nums) {
        int currsum = nums[0];
        int maxsum = nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i-1] < nums[i]){
                currsum = currsum + nums[i];
            }else{
                currsum = nums[i];
            }
            maxsum = Math.max(maxsum,currsum);
        }
        return maxsum;
    }
}