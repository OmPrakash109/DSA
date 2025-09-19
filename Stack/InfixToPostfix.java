package Stack;

/*precedence order of operators:
 ^
 * /
 + -
 */
import java.util.Scanner;
import java.util.Stack;

public class InfixToPostfix
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String infix = sc.nextLine();
        String postfix = convertInfixToPostfix(infix);
        System.out.println(postfix);
    }

    public static String convertInfixToPostfix(String infix)
    {
        Stack<Character> st = new Stack<>();    //stack to store the operators
        String result = "";

        for(int i = 0; i < infix.length(); i++)
        {
            char ch = infix.charAt(i);
            if(Character.isLetterOrDigit(ch))  //using built-in function of Character class to check if the current character is a letter or a digit, if yes directly adding into 'result' String
            {                                  //the logic of the  condition can be manually written as - ((ch >= '0' && ch <= '9') || (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')), which converts the ch into its ASCII value and compare
                result += ch;
            }
            else
            {
                if(st.isEmpty() || precedence(ch) > precedence(st.peek()) || ch == '(')
                {
                    st.push(ch);
                }
                else
                {
                    if(ch==')')
                    {
                        while(!st.isEmpty() && st.peek() != '(')
                        {
                            result += st.pop();
                        }
                        st.pop();
                    }
                    else {
                        while(!st.isEmpty() && precedence(ch) <= precedence(st.peek()))
                        {
                            char popped = st.pop();
                            result += popped;
                        }
                        st.push(ch);
                    }

                }
            }
        }
        while(!st.isEmpty())
        {
            result += st.pop();
        }
        return result;
    }

    //defining precedence order through precedence method
    public static int precedence(char ch)
    {
        switch(ch)
        {
            case '+':
            case '-':    //fall through property of switch-case: we can write multiple cases like this with common return statement
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
        }
        return 0; // to satisfy the syntax, for characters other than, ^ * / + - , like ( )
    }
}
