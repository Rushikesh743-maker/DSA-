class Solution {
    public int[] runningSum(int[] nums) {
        int n=nums.length;
        int[] sum=new int[n];
        int total=0;
        for(int i=0;i<n;i++){
            total=total+nums[i];
            sum[i]=total;
        }
        return sum;
    }
}