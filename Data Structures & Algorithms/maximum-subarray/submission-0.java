class Solution {
    public int maxSubArray(int[] nums) {
        int BSL = 0;
        int BED = 0;
        int maxofarr = nums[0];
        for(int i = 0;i < nums.length; i++){
        if(nums[i] > maxofarr){
            maxofarr = nums[i];
        }


        BSL = Math.max(BSL + nums[i], 0);
        BED = Math.max(BED, BSL);
        }

        if(BED == 0){
            return maxofarr;
        }
        return BED;







    }
}
