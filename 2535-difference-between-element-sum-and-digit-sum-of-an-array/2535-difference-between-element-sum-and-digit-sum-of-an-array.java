class Solution {
    public int differenceOfSum(int[] nums) {
        int sum=0;
        int num_sum=0;
        for(int ele: nums){
            sum+=ele;
            while(ele!=0){
                num_sum+=ele%10;
                ele/=10;
            }
        }
        return Math.abs(num_sum-sum);
    }
}