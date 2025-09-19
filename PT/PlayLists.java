package PT;

//logic - similar to 2Sum using HashMap, for each number we subtract from playTime and apply 2sum logic on that

import java.util.*;

public class PlayLists
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int playTime = sc.nextInt();
        String[] songsDuration1 = sc.nextLine().split(" ");
        int[] songsDuration = new int[songsDuration1.length];
        for(int i = 0; i < songsDuration.length; i++)
        {
            songsDuration[i] = Integer.parseInt(songsDuration1[i]);
        }

        int numOfPlayLists = calcNumOfPlayLists(playTime, songsDuration);

    }

    public static int calcNumOfPlayLists(int playTime, int[] songsDuration)
    {
        int count = 0;
        int n = songsDuration.length;

        for(int i = 0; i < n - 2; i++)       //till n - 2 as we have to find 3 numbers so if we are 3rd last position of array then only we can get 3 numbers from there
        {
            Set<Integer> set = new HashSet<>();         //HashSet and not HashMap as we just have to perform look up and don't have to store indices
            int remPlayTime = playTime - songsDuration[i];
            for(int  j = i + 1; j < n; j++)
            {
                int diff = remPlayTime - songsDuration[j];
                if(set.contains(diff))
                {
                    count++;
                }
                else
                {
                    set.add(songsDuration[j]);
                }
            }

        }
        return count;
    }

}
