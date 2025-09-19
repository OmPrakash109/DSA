package TUF.Graphs.BFS_DFS;

/*
Example 1:

Input: beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
Output: 5
Explanation: One shortest transformation sequence is "hit" -> "hot" -> "dot" -> "dog" -> cog", which is 5 words long.
Example 2:

Input: beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log"]
Output: 0
Explanation: The endWord "cog" is not in wordList, therefore there is no valid transformation sequence.
*/

/*
Optimal Approach - Graph - BFS - as we have to get minimum number of steps from beginWord to endWord. And also, to go from beginWord to endWord, we have to check all possible combination at that level
and move with one that exists in word list as next level, as we move level-by-level that's also why BFS.
*/

import java.util.*;

public class Word_Ladder_1
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String beginWord = sc.nextLine();
        String endWord = sc.nextLine();
        String[] wordList = sc.nextLine().split(" ");

        int minLadderLength = ladderLength(beginWord, endWord, wordList);
        System.out.println(minLadderLength);
    }

    public static int ladderLength(String beginWord, String endWord, String[] wordList)
    {
        Queue<Pair2> q = new LinkedList<>();        //Queue to store Pair of words and steps (typical BFS stuff)
        Set<String> set = new HashSet<>(Arrays.asList(wordList));       //we converted wordList to Set for faster lookup of word, if it exists in set, if it does, we remove that word from set so that,
                                                                        // that word doesn't become part of transformation sequence again, It works like visited array.
        q.offer(new Pair2(beginWord, 1));       // SEEDING ; passed 1 with beginWord as beginWord is first word in the transformation sequence, so transformation sequence length/steps would be 1.
        if(set.contains(beginWord))     //if beginWord is there is wordList, we remove it so that it does not become the part of transformation sequence again
        {
            set.remove(beginWord);
        }

        while(!q.isEmpty())     //normal Queue stuff after Seeding.
        {
            Pair2 pair = q.poll();      //pop front of Queue and store word and steps in separate variables
            String word = pair.word;
            int steps = pair.steps;

            if(word.equals(endWord)) return steps;      //kinda base case - when we get word (from transformation sequence) which is equal to endWord, means tra seq has been completed, so return steps taken in reaching in that word.

            for(int i = 0; i < word.length(); i++)      //after popping each word (which is last word of the transformation sequence so far), we check all possibilities by changing each index char(one at time) from 'a' to 'z', if that exists in set,
            {                                           // means that word differs by 1 char and hence can be part of transformation seq, so we offer it into Queue with + 1 in steps, and remove it from set so that it doesn't become part of seq again.
                char[] replacedCharArray = word.toCharArray();      //for placing chars at each index, we convert word to char Array each time, so that we change char of that index only.

                for(char ch = 'a'; ch <= 'z'; ch++)
                {
                    replacedCharArray[i] = ch;      //changing the index i value of word.
                    String replacedWord = new String(replacedCharArray);     //and to check whether word, that we're getting after changing 1 char, exists in set or not, we convert char Array to String back again.

                    if(set.contains(replacedWord))      //if 1 char changed word exists in set, means it will part of tra seq, so we offer it into q and remove from set.
                    {
                        q.offer(new Pair2(replacedWord, steps+1));
                        set.remove(replacedWord);
                    }
                }
            }
        }
        return 0;           //if control comes here, means we didn't reach to endWord and Queue has become empty, so we return 0
    }
}

//User-defined type Pair
class Pair2
{
    String word;
    int steps;
    public Pair2(String word, int steps)
    {
        this.word = word;
        this.steps = steps;
    }
}
