class Solution {
    public int calPoints(String[] operations) {
        //Mistake 1 I used == instead of equals in String

        Stack<Integer>stack=new Stack<>();

        for(int i=0;i<operations.length;i++){
            if(operations[i].equals("+")){
                //Get previous two scores
                int top=stack.pop();
                int second=stack.peek();

                int sum=top+second;
                stack.push(top);
                stack.push(sum);
                

            }else if(operations[i].equals("D")){
                int x=stack.peek();
                stack.push(x*2);


            }else if(operations[i].equals("C")){
                stack.pop();

            }else{
                //convert String into Integer and push
                stack.push(Integer.parseInt(operations[i]));


            }
        }

        //calculate sum of all valid scores
        int total=0;

        while(!stack.isEmpty()){
            total+=stack.pop();
        }

        return total;
        
    }
}