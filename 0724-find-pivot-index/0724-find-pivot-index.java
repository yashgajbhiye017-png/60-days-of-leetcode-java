class Solution {
    public int pivotIndex(int[] nums) {
        int total = 0;
        
        for (int i = 0; i < nums.length; i++){
            total += nums[i];
        }
        int left = 0;
        for (int j = 0; j < nums.length; j++){
            int right = total - nums[j] - left;
            if(left == right){
                return j;
            }else{
                left += nums[j];
            }
        }
        return -1;
    }
}