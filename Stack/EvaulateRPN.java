package Stack;

    /*Logic:
    if any operand appears, push it to stack after converting it to integer,
    if any operator appears, pop the 2 elements from stack (treat 1st pop as 2nd value and 2nd pop as 1st value), and the push back the result after performing the ops on the popped values, back to the stack.
    Finally return the top of the stack (by popping it).*/


import java.util.Scanner;
import java.util.Stack;

public class EvaulateRPN
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String[] input = sc.nextLine().split(" ");

        int result = evaluateRPN(input);
        System.out.println(result);
    }

    public static int evaluateRPN(String[] input)
    {
        Stack<Integer> st = new Stack<>();  //stack to store the digits and result of so far evaluation


        for(int i = 0; i < input.length; i++)
        {
            if(input[i].equals("+"))
            {
                int v2 = st.pop();
                int v1 = st.pop();
                st.push(v1+v2);
            }
            else if(input[i].equals("-"))
            {
                int v2 = st.pop();
                int v1 = st.pop();
                st.push(v1-v2);
            }
            else if(input[i].equals("*"))
            {
                int v2 = st.pop();
                int v1 = st.pop();
                st.push(v1*v2);
            }
            else if(input[i].equals("/"))
            {
                int v2 = st.pop();
                int v1 = st.pop();
                st.push(v1/v2);
            }
            else
            {
                st.push(Integer.parseInt(input[i]));
            }
        }
        return st.pop();
    }
}
