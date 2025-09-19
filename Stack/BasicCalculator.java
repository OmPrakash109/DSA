package Stack;

/*logic - take two variables 'res' and 'sign' and initialize res = 0 and sign = 1. Start iterating to given Mathematical expression (which is a infix String):
- Whenever get a digit, multiply it with the 'sign' and add to the 'res'.
- Whenever get a operator(+ or -), update this into 'sign', if + the with 1, if - then with -1.
- Whenever get a opening bracket (, push the 'res' and 'sign' (in this order) into the Stack and reset 'res' to 0 and 'sign' to 1.
- Whenever get a closing bracket ), multiply 'res' with 1st pop of Stack (as it was sign) and then add it with 2nd pop of the Stack (as it was result of previous scope)
*/

import java.util.Scanner;
import java.util.Stack;

public class BasicCalculator
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String expression = sc.nextLine();
        int result = evaluateExpression(expression);
        System.out.println(result);
    }

    public static int evaluateExpression(String s)
    {
        Stack<Integer> st = new Stack<>();
        int res = 0, sign = 1;  //initializing result with 0 and sign with +1

        for(int i = 0; i < s.length(); i++)
        {
            if(s.charAt(i) >= '0' && s.charAt(i) <= '9')  //if digit
            {
                int num = 0;    //this num holds the current digit or sequence of digits
                while(i < s.length() && s.charAt(i) >= '0' && s.charAt(i) <= '9') //until series of digit continues, within the bound
                {
                    num = num * 10 + (s.charAt(i) - '0');    //subtracting '0' form digit in char form converts it into int form utilizing ASCII values
                    i++;
                }
                res += num*sign;    //multiply the current digit/digits with current sign and add it to result
                i--;    //It is important to decrement - by 1 before next iteration as for loop will already increase i by 1

            }
            else if(s.charAt(i) == '-') sign = -1;   //if +
            else if(s.charAt(i) == '+') sign = 1;    //if -
            else if (s.charAt(i) == '(')     //if (
            {
                st.push(res);   //it is important to first push result into stack and then sign
                st.push(sign);  //as while popping we consider 1st pop as sign and 2nd pop as result
                res = 0;    //reset result to 0
                sign = 1;   //reset result to +1
            }
            else if(s.charAt(i) == ')')      //if )
            {
                res *= st.pop();   //when closing bracket appears, first multiply the result with 1st pop and then add 2nd pop to the result
                res += st.pop();
                //res = (res * st.pop()) + st.pop(); //can also write above 2 lines in singel line as this
            }
        }
        return res; //returning res which holds the value of the expression after evaluation
    }
}

//In this q, we've to update current character value inside the while loop after advancing i, so we used s.charAt(i) instead of storing it in some char type variable.

/*This code ignores whitespaces implicitly because it only takes action when the current character is:
- A digit
- A '+', '-', '(', or ')'*/