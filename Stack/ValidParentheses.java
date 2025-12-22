package Stack;

import java.util.Scanner;
import java.util.Stack;

public class  ValidParentheses
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

       boolean isValid =  checkForValidParentheses(s);
       System.out.println(isValid ? "Valid" : "Invalid");
    }

    static boolean checkForValidParentheses(String s)
    {
        int len = s.length();

        Stack<Character> st = new Stack<>();    //using stack, as in this question, we can check validity of parentheses as when closing parentheses of any type <) or } or ]> comes then we check if it's previous parentheses is of same or not <( or { or [> and that we can directly using stack's top

        for(int i = 0; i < len; i++)
        {
            char ch = s.charAt(i);
            if(ch == '(' || ch == '{' || ch == '[')
            {
                st.push(ch);
            }
            else if(!st.empty() && ((ch == ')' && st.peek() == '(') || (ch == '}' && st.peek() == '{') || (ch == ']' && st.peek() == '['))) //only if stack is not empty, we can pop to prevent underflow. AND if we encounter closing parentheses we have to check if stack's top have parentheses of opposite type or not, if opp then only we can pop else it will be random invalid parentheseses
            {
                st.pop();
            }
            else
            {
                return false;
            }
        }
        if(st.empty())
        {
            return true;
        }
        else
        {
            return false;
        }
    }

}
