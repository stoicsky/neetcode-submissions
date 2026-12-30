class Solution {
    public int lengthOfLongestSubstring(String s) {
        //By HashMap-> we will store the left and then we can fetch and make our bucket 

        HashMap<Character,Integer>map=new HashMap<>();
        //2 Pointers
        int left=0;
        int maxLen=0;

        for(int right=0;right<s.length();right++){

            if(map.containsKey(s.charAt(right))&& map.get(s.charAt(right)) >= left){
                left=map.get(s.charAt(right))+1;
            }

            map.put(s.charAt(right),right);
            maxLen=Math.max(maxLen,right-left+1);

        }
        return maxLen;
    }
}
