class Solution {
    public int minimumOperations(int[] nums) {
        
        int minNum = nums[0];
        int countOp = 0;
        int prevVal = nums[nums.length -1];
        int zeroCount= 0;
        while (minNum != 0){
            zeroCount=0;
            for(int i=1 ; i < nums.length; i++){
                if ((nums[i-1] < nums[i]) && ((nums[i-1] !=0) && (nums[i] !=0))){
                    minNum= nums[i-1];
                } else if(nums[i] != 0){
                    minNum= nums[i];
                }
            }
        

        for(int i=0 ; i < nums.length; i++){
            if (nums[i] != 0){
                nums[i] -= minNum;
            }
        }
        countOp+=1;
        if (zeroCount == nums.length){
            return countOp;
        }
        }
        return 0;
    }
}