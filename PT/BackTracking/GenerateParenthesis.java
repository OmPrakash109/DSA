package PT.BackTracking;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GenerateParenthesis
{
    public static List<String> generateAllPairs(int n, int open, int close, String str, List<String> ans)
    {
        //base case
        if(close == n)
        {
            ans.add(str);
            return ans;
        }

        //recursive cases
        if(open < n)
        {
            generateAllPairs(n, open + 1, close, str + "(", ans);
        }

        if(close < open)
        {
            generateAllPairs(n, open, close + 1, str + ")", ans);
        }
    return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> list = new ArrayList<>();
        String str = "";

        System.out.println("Enter the number of pairs of parentheses: ");
        int n = sc.nextInt();

        List<String> ans = generateAllPairs(n, 0, 0, str, list);
        System.out.println("All possible combinations of well-formed parenthesis: ");
        System.out.println(ans);


    }
}
