package PT;

import java.util.Scanner;

public class BinaryStringSolution
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String binStr = sc.nextLine();

        int answer = binaryStringSolution(binStr.toCharArray());
        System.out.println(answer);
    }

    public static int binaryStringSolution(char[] binStr)
    {
        if(binStr.length % 2 == 0) return -1;       //as mentioned in q, it should be of odd length

        int res = binStr[0] - '0';

        for(int i = 1; i < binStr.length - 1; i+=2)     //+=2 as we are traversing on either of A,B or C and range is 1 to second last, as for each i, we consider its previous and next
        {
            if(binStr[i] == 'A')
            {
                res = res & (binStr[i+1] - '0');
            }
            else if(binStr[i] == 'B')
            {
                res = res | (binStr[i+1] - '0');
            }
            else if(binStr[i] == 'C')
            {
                res = res ^ (binStr[i] - '0');
            }
        }
        return res;

    }
}
