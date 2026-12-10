class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n = nums.length;
        int cn1=0;
        int maxid =0;
        for(int i=0;i<n;i++){
            if(nums[i]==1){
                cn1++;
              maxid = Math.max(maxid,cn1);

            }else{
                cn1=0;
            }
        }
        return maxid;
    }
}