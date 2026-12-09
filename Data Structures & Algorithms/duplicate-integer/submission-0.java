class Solution {
    public boolean hasDuplicate(int[] nums) {
        int count = 0;
        for(int i = 0; i<nums.length - 1; i++){
            int firstElement = nums[i];
            for(int j = i+1 ; j<nums.length;j++){
            if(firstElement == nums[j]){
                count++;
            }
          }
        }
        if(count >= 1){
            return true;
        }
        else{
            return false;
        }
        
    }
}