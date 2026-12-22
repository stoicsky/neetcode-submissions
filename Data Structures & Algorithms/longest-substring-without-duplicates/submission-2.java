class Solution {
    public int lengthOfLongestSubstring(String s) {

        //We will solve it using Hashset and sliding window + 2 pointer(left and right)
        //First I will take left=0 and right=0
        // we will maintain a window in which characters are not repeating
        //we will be taking maximum length as right-left+1
        //if we get any repeating character then aakash we need to remove that character and update our left to that character +1
        //our window will start from here now left again we will process

        Set<Character>set=new HashSet<>();

        //2Pointer
        int left=0;
        //int right=0;

        //maxLength initilization
        int maxLen=0;

        for(int right=0;right<s.length();right++){

            while(set.contains(s.charAt(right))){
                //intilizae starting point of window
                set.remove(s.charAt(left));
                left++;

            }
            set.add(s.charAt(right));

            maxLen=Math.max(maxLen,right-left+1);

        }
        return maxLen;
        
    }
}
