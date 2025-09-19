package BackTracking;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CombinationSum
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] candidates = new int[n];
        for(int i = 0; i < n; i++)
        {
            candidates[i] = sc.nextInt();
        }

        int target = sc.nextInt();
        List<List<Integer>> res = combinationSum(candidates, target);
        System.out.println(res);
    }

    static List<List<Integer>> res = new ArrayList<>();    //global list of lists to store the possible combinations that adds up to target

    //We have to return all possible combinations of numbers from the array 'candidates' that adds up to the target, same number can be repeated any number of times (avoiding permutations)
    public static List<List<Integer>> combinationSum(int[] candidates, int target)
    {
        //no need of boolean array used[] here as here any element can be visited any number of times
        List<Integer> temp = new ArrayList<>();     //list to store current possible combination that adds up to target
        combinations(candidates, target, temp, 0);  //calling the method which will apply backtracking 5 states and do the required work.
        return res;
    }

    public static void combinations(int[] candidates, int target, List<Integer> temp, int index)   //return type of void as it is not returning list, rather it is just doing all the works and storing in global list of lists 'res'
    {
        //Goal state
        if(target == 0)
        {
            res.add(new ArrayList<>(temp));
            return;
        }

        //Exploration state
        for(int i = index; i < candidates.length; i++)  //we are starting with index to avoid permutations means we don't want to consider for example, [2.3.1] different from [1,3.2], in each recursion call i will get new index value
        {
            if(candidates[i] <= target)     //NOTE: must use equal to also as, '<=' as we should allow when candidates[i] == target too.
            {
                //Action state - do state
                temp.add(candidates[i]);

                //Recursion call
                combinations(candidates, target - candidates[i], temp, i);    //we are passing leftout/reduced target value for that combination, and also we are passing 'i' and not 'i+1' as we can have repeated numbers, and this i will act as new initializer value for the loop;

                //Backtracking/Undo state
                temp.remove(temp.size()-1); //in backtracking, removing the last added element to try out next element for new combination
            }
        }
    }
}
