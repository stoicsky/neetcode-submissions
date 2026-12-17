class Solution {
    public int singleNumber(int[] nums) {
        //XOR

        int result=0;

        for(int num:nums){
            result=result^num;
        }
        return result;
    }
}
