package Training;

/*
If the XOR of all the elements in the given piles array is not 0, means the player who stared the game/played first move will be the winner.
Else if the XOR of all the elements in the given piles array is 0, means the player who made first move is not winner so 2nd player would be winner in this case.
*/

import java.util.Scanner;

public class NimGame_StoneWinner
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] input = sc.nextLine().split(" ");
        int[] piles = new int[input.length];
        for(int i = 0; i < piles.length; i++)
        {
            piles[i] = Integer.parseInt(input[i]);
        }

        int startPlayer = sc.nextInt();

        findWinner(piles, startPlayer);
    }

    public static void findWinner(int[] piles, int startPlayer)
    {
        int XOR = 0;
        for(int pile : piles)
        {
            XOR ^= pile;
        }

        if(XOR == 0)
        {
            if(startPlayer == 1)
            {
                System.out.println("Winner : Player 2");
            }
            else
            {
                System.out.println("Winner : Player 1");
            }
        }
        else
        {
            if(startPlayer == 1)
            {
                System.out.println("Winner : Player 1");
            }
            else
            {
                System.out.println("Winner : Player 2");
            }
        }
    }
}
