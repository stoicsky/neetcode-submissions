class Solution {
    public boolean isValid(String s) {
        
        HashMap<Character,Character>map=new HashMap<>();
        //we can use a HashMap to store closing brackets as keys and opening brackets as values.
        map.put(')','(');
        map.put('}','{');
        map.put(']','[');

        Stack<Character>stack=new Stack<>();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            if(!map.containsKey(ch)){
                stack.push(ch);

            }else{
                if(stack.isEmpty() || stack.pop()!=map.get(ch)){
                    return false;
                }
            }
        }

        return stack.isEmpty();



    }
}
