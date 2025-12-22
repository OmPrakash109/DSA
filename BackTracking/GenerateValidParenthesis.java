package BackTracking;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//if sum is 0 then only that is included in answer

public class GenerateValidParenthesis
{
    //2 global varibales, answer and currentSeq
   static List<String> answer = new ArrayList<>();
    static ArrayList<Character> currentSeq = new ArrayList<>();

    public static void recursion(int index, int sum, int L)
    {
        //base case
        if(index == L)
        {
            if(sum == 0)
            {
                //['(', '(', ')', ')'] ---> "(())"
                StringBuilder s = new StringBuilder();

                for(int i = 0; i < currentSeq.size(); i++)
                {
                    s.append(currentSeq.get(i));
                }
                answer.add(s.toString());
            }
            return;
        }

        //recursion case ~ options
        if(sum < L/2)
        {
            //option1 - add a opening bracket
            currentSeq.add('(');
            recursion(index + 1, sum + 1, L);
            currentSeq.remove(currentSeq.size() - 1); // akhiri index pe jo bhi add hua hai, usko remove karna hota hai
        }

        if(sum > 0) // there are already opening bracket present
        {
            //option2 - add a closing bracket
            currentSeq.add(')');
            recursion(index + 1, sum - 1, L);
            currentSeq.remove(currentSeq.size() - 1); //jab bhi sum recursion me kuch change karte to usko remove/revert kar dete, backtrack karke piche jaane ke liye when stuck
        }

    }

    public static List<String> generateParenthesis(int n)
    {
        // n pairs = 2*n length
        recursion(0, 0, 2*n);
        return answer;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<String> answer = generateParenthesis(n);
        System.out.println(answer);

    }
}






/*
 The code provided generates all possible valid combinations of n pairs of parentheses. It uses backtracking to build these combinations by making recursive calls that decide whether to add an opening or a closing bracket at each position in the current sequence.

Here's a breakdown of how the code works:

Key Variables and Parameters
answer: A static list that stores all valid parentheses combinations as strings.
currentSeq: An ArrayList that keeps track of the current sequence being formed during recursion.
recursion(int index, int sum, int L):
index: Tracks the current position in the sequence.
sum: Tracks the balance of parentheses, where sum represents the difference between opening and closing brackets.
L: The total length of the sequence to form, which is 2 * n (since each pair has one opening and one closing bracket).
Base Case
In the recursion method:

Base Case:
If index == L, it means we have completed a full sequence of length L.
The sequence is only added to answer if sum == 0, indicating a balanced sequence (equal number of opening and closing brackets).
Recursive Case
The recursive case has two main options:

Add an Opening Bracket ('('):

This is allowed only if sum < L / 2, ensuring we don’t exceed n opening brackets.
If allowed, we add '(' to currentSeq, increase sum by 1 (since it’s an opening bracket), and call recursion with index + 1.
After this call, we remove the last character to backtrack and explore other possibilities.
Add a Closing Bracket (')'):

A closing bracket can only be added if sum > 0, ensuring we have an unmatched opening bracket.
We add ')' to currentSeq, decrease sum by 1 (since it’s a closing bracket), and call recursion with index + 1.
After this call, we backtrack by removing the last character.
Function generateParenthesis(int n)
This function initializes the recursive process to find all valid combinations of n pairs of parentheses by calling recursion(0, 0, 2 * n).
The resulting combinations are returned in answer.
Example Execution
Let's walk through an example where n = 2 (i.e., we want combinations of 2 pairs of parentheses):

recursion(0, 0, 4) starts with an empty sequence.
The first recursive call adds '(', making sum = 1.
The next recursive call adds another '(', making sum = 2.
Since sum == L / 2, it tries to add ')', making sum = 1.
Another ')' is added, resulting in sum = 0 and index == L, so "(())" is added to answer.
The backtracking process continues exploring other combinations, eventually finding all valid sequences like "(())" and "()()".

Output
For n = 2, the output is:

plaintext
Copy code
[(()), ()()]
*/