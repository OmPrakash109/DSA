package BackTracking;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Permutations
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String[] arr = sc.nextLine().split(" ");
        int len = arr.length;
        int[] nums = new int[len];
        for(int i = 0; i < len; i++)
        {
            nums[i] = Integer.parseInt(arr[i]);
        }

        List<List<Integer>> res = permute(nums);
        System.out.println(res);
    }

    static List<List<Integer>> res = new ArrayList<>(); // This is our result collector. We need to store multiple permutations, and each permutation is itself a list of integers. We declared it global as All recursive calls need access to add their final permutations here.

    public static List<List<Integer>> permute(int[] nums)
    {
        List<Integer> temp = new ArrayList<>();     //  stores the current permutations being built
        boolean[] used = new boolean[nums.length];  // to Track which elements we've already used in current permutation (as repetitions are not allowed in permutations unless specified), Each index corresponds to an element in 'nums', All 'false' initially (nobody is used yet).

        doPermutations(nums, temp, used);   //Start the recursive exploration, like here, Go arrange every number in all possible ways
        return res; //Return all collected permutations
    }

    public static void doPermutations(int[] nums, List<Integer> temp, boolean[] used)   //nums: Original array (never changes)  |   used: Current state of which elements are taken   |    temp: Current permutation being built
    {
        //Goal State
        if(temp.size() == nums.length)  //If current permutation has same length as original array, means we have got all numbers for current permutations as A complete permutation uses every element exactly once.
        {
            res.add(new ArrayList<>(temp));     //we add copy of 'temp' Because temp keeps changing as we backtrack, if we write res.add(temp) it would add the same reference multiple times
            return; //Exit this recursive branch
        }

        //Exploration State - Try every possible element for the current position

        for(int i = 0; i < nums.length; i++)
        {
            if(used[i] == false)    //Availability check - Only proceed if this element hasn't been used in current permutation. It Prevents duplicates in same permutation (each element used exactly once)
            {
                //Action state - do state
                temp.add(nums[i]);   //Adding current element to the permutation being built
                used[i] = true;     //as soon as adding current element to the permutation being built, Mark this element as taken

                //Recursive call - The Recursive Leap
                doPermutations(nums, temp, used);   //Explore all possibilities with current choice made. Now that we've placed this element, arrange everyone else in all possible ways

                //BackTracking/Undo state - whatever action we are taking, exactly opposite we do
                temp.remove(temp.size()-1);     //Remove the last added element, We just added nums[i], so it's at the end
                used[i] = false;    //Mark element as available again so they are available for other positions,
            }
        }
    }
}



/*
Permutation Backtracking - Complete Dry Run
Input: nums = [1, 2, 3]
Goal: Generate all permutations → [[1,2,3], [1,3,2], [2,1,3], [2,3,1], [3,1,2], [3,2,1]]
Initial Setup
res = []                    // Global result list
nums = [1, 2, 3]           // Input array
temp = []                  // Current permutation being built
used = [false, false, false]  // Track which elements are used

Call Stack Visualization
CALL 1: permutation(nums, used=[F,F,F], temp=[])
Goal Check: temp.size() == 3? → 0 == 3? → NO, continue exploring
For Loop: i = 0 to 2
i = 0 (trying nums[0] = 1)
Check: used[0] == false? → true == false? → YES, proceed

DO ACTION:
temp.add(nums[0])     → temp = [1]
used[0] = true        → used = [T,F,F]

RECURSIVE CALL → Go to CALL 2

CALL 2: permutation(nums, used=[T,F,F], temp=[1])
Goal Check: temp.size() == 3? → 1 == 3? → NO, continue exploring
For Loop: i = 0 to 2
i = 0 (trying nums[0] = 1)
Check: used[0] == false? → true == false? → NO, skip
i = 1 (trying nums[1] = 2)
Check: used[1] == false? → false == false? → YES, proceed

DO ACTION:
temp.add(nums[1])     → temp = [1,2]
used[1] = true        → used = [T,T,F]

RECURSIVE CALL → Go to CALL 3

CALL 3: permutation(nums, used=[T,T,F], temp=[1,2])
Goal Check: temp.size() == 3? → 2 == 3? → NO, continue exploring
For Loop: i = 0 to 2
i = 0 (trying nums[0] = 1)
Check: used[0] == false? → true == false? → NO, skip
i = 1 (trying nums[1] = 2)
Check: used[1] == false? → true == false? → NO, skip
i = 2 (trying nums[2] = 3)
Check: used[2] == false? → false == false? → YES, proceed

DO ACTION:
temp.add(nums[2])     → temp = [1,2,3]
used[2] = true        → used = [T,T,T]

RECURSIVE CALL → Go to CALL 4

CALL 4: permutation(nums, used=[T,T,T], temp=[1,2,3])
Goal Check: temp.size() == 3? → 3 == 3? → YES!
🎉 FOUND COMPLETE PERMUTATION!
res.add(new ArrayList<>(temp))  → res = [[1,2,3]]
return  → Go back to CALL 3

BACK TO CALL 3: After recursive call returned
UNDO ACTION (Backtrack):
temp.remove(temp.size()-1)  → temp = [1,2]  (removed 3)
used[2] = false            → used = [T,T,F]  (freed up 3)

For loop continues... but i = 2 was last iteration
→ Exit for loop, return to CALL 2

BACK TO CALL 2: After recursive call returned
UNDO ACTION (Backtrack):
temp.remove(temp.size()-1)  → temp = [1]    (removed 2)
used[1] = false            → used = [T,F,F] (freed up 2)

For loop continues to i = 2...
i = 2 (trying nums[2] = 3)
Check: used[2] == false? → false == false? → YES, proceed

DO ACTION:
temp.add(nums[2])     → temp = [1,3]
used[2] = true        → used = [T,F,T]

RECURSIVE CALL → Go to CALL 5

CALL 5: permutation(nums, used=[T,F,T], temp=[1,3])
Goal Check: temp.size() == 3? → 2 == 3? → NO, continue exploring
For Loop: i = 0 to 2
i = 0: used[0] = true → Skip
i = 1 (trying nums[1] = 2)
Check: used[1] == false? → false == false? → YES, proceed

DO ACTION:
temp.add(nums[1])     → temp = [1,3,2]
used[1] = true        → used = [T,T,T]

RECURSIVE CALL → Go to CALL 6

CALL 6: permutation(nums, used=[T,T,T], temp=[1,3,2])
Goal Check: temp.size() == 3? → 3 == 3? → YES!
🎉 FOUND COMPLETE PERMUTATION!
res.add(new ArrayList<>(temp))  → res = [[1,2,3], [1,3,2]]
return → Go back to CALL 5

Continue This Pattern...
The algorithm continues this process, systematically exploring every possibility:
Complete Execution Tree
Start: temp=[], used=[F,F,F]
│
├─ Try 1: temp=[1], used=[T,F,F]
│  ├─ Try 2: temp=[1,2], used=[T,T,F]
│  │  └─ Try 3: temp=[1,2,3] → ✅ Save [1,2,3]
│  │     Backtrack: temp=[1,2], used=[T,T,F]
│  │  (No more options, backtrack)
│  │  Backtrack: temp=[1], used=[T,F,F]
│  │
│  └─ Try 3: temp=[1,3], used=[T,F,T]
│     └─ Try 2: temp=[1,3,2] → ✅ Save [1,3,2]
│        Backtrack: temp=[1,3], used=[T,F,T]
│     (No more options, backtrack)
│     Backtrack: temp=[1], used=[T,F,F]
│  (No more options, backtrack)
│  Backtrack: temp=[], used=[F,F,F]
│
├─ Try 2: temp=[2], used=[F,T,F]
│  ├─ Try 1: temp=[2,1], used=[T,T,F]
│  │  └─ Try 3: temp=[2,1,3] → ✅ Save [2,1,3]
│  │
│  └─ Try 3: temp=[2,3], used=[F,T,T]
│     └─ Try 1: temp=[2,3,1] → ✅ Save [2,3,1]
│
└─ Try 3: temp=[3], used=[F,F,T]
   ├─ Try 1: temp=[3,1], used=[T,F,T]
   │  └─ Try 2: temp=[3,1,2] → ✅ Save [3,1,2]
   │
   └─ Try 2: temp=[3,2], used=[F,T,T]
      └─ Try 1: temp=[3,2,1] → ✅ Save [3,2,1]
Key Observations from the Dry Run
1. Systematic Exploration

We try every element in every position
The nested structure ensures we explore all possibilities
No permutation is missed, no permutation is repeated

2. State Management

temp builds up during recursion, gets trimmed during backtracking
used gets marked during recursion, gets unmarked during backtracking
Perfect symmetry: every DO has a corresponding UNDO

3. The Magic of Backtracking
When we save [1,2,3], temp=[1,2,3]
After backtracking, temp=[1,2]
After more backtracking, temp=[1]
Now we can build [1,3,2] starting from temp=[1]
4. Why We Need new ArrayList<>(temp)
At CALL 4: temp = [1,2,3] → Save this
At CALL 6: temp = [1,3,2] → Save this

If we saved temp directly (by reference):
- Both res[0] and res[1] would point to the same temp object
- Final result would be wrong because temp keeps changing
5. Call Stack Depth

Maximum depth = length of nums (3 in this case)
At each level, we're deciding what element goes in that position
Base case (depth 3) is when we have a complete permutation

Memory State at Key Points
When First Permutation Found:
Call Stack: CALL1 → CALL2 → CALL3 → CALL4
temp: [1,2,3]
used: [T,T,T]
res: [[1,2,3]]
After Backtracking to Try Second Combination:
Call Stack: CALL1 → CALL2 → CALL5
temp: [1,3]
used: [T,F,T]
res: [[1,2,3]]
Final State:
Call Stack: Empty (all calls returned)
temp: [] (back to original state)
used: [F,F,F] (back to original state)
res: [[1,2,3], [1,3,2], [2,1,3], [2,3,1], [3,1,2], [3,2,1]]
This dry run shows how backtracking elegantly explores the entire solution space by making choices, exploring their consequences, then undoing those choices to explore alternatives.
*/