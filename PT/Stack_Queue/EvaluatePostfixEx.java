package PT.Stack_Queue;

import java.util.Scanner;
import java.util.Stack;

public class EvaluatePostfixEx
{
    public static String evaluatePostfixExpression(String str)
    {
        Stack<Integer> st = new Stack<>();  //since we are just storing operands either initially or after operation in stack, so its type is Integer
        for(int i = 0; i < str.length(); i++)   //if we use str.charAt(i) then it iterates through each character of string considering it as a character
        {                                       //or instead of using str.charAt(i), so use enhanced for loop/for-each loop to iteration over each character
            char ch = str.charAt(i);
            if(ch == '+' || ch == '-' || ch == '*' || ch == '/')
            {
                int pop1 = st.pop();
                int pop2 = st.pop();
                int result = 0;

                if(ch == '+')
                {
                    result = pop2 + pop1;
                }
                else if(ch == '-')
                {
                    result = pop2 - pop1;
                }
                else if(ch == '*')
                {
                    result = pop2 * pop1;
                }
                else if(str.charAt(i) == '/')
                {
                    result = pop2/pop1;
                }
                st.push(result);
            }
            else if(Character.isDigit(ch))
            {
                st.push(ch - '0');
            }

        }
        return String.valueOf(st.pop());
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();
        String result = evaluatePostfixExpression(input);
        System.out.println(result);
    }
}
