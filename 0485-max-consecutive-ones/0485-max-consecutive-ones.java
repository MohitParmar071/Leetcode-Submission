class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max =-1;
        int checkmax =0;

        for(int i=0; i<nums.length; i++){
            if(nums[i] == 1){
                checkmax++;
            }else{
                max = max > checkmax ? max : checkmax;
                checkmax = 0;
            }
        }

             max = max > checkmax ? max : checkmax;


       return max;
    }
}