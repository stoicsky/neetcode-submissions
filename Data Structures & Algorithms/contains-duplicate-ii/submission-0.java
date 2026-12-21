class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        /*
        This is another optimal approach and a very important interview pattern.

Idea: Maintain a sliding window containing at most k previous elements.

If the current element already exists in the window, we found a duplicate within distance k.
        */

        //We will create window by using set

        HashSet<Integer>hs=new HashSet<Integer>();

        for(int i=0;i<nums.length;i++){

            if(hs.contains(nums[i])){
                return true;
            }

            hs.add(nums[i]);

            if(hs.size()>k){
                hs.remove(nums[i-k]);
            }
        }
        return false;
        
    }
}