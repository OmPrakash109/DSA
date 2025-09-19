package HashMap__;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class IndicesOfMultipleOccurOfElement
{
    static void calcIndicesOfElement(int[] arr)
    {
        int len = arr.length;

        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();

        for(int i = 0; i < len; i++)
        {
            if(map.containsKey(arr[i]))
            {
                map.get(arr[i]).add(i);
            }
            else
            {
                ArrayList<Integer> list = new ArrayList<>();
                list.add(i);
                map.put(arr[i], list);
            }
        }

        for(Map.Entry<Integer, ArrayList<Integer>> me : map.entrySet())
        {
            System.out.println(me.getKey() + " - " + me.getValue());
        }

    }
    public static void main(String[] args) {
        int[] arr = {10, 11, 10, 23, 22, 11, 22, 10};

        calcIndicesOfElement(arr);
    }
}
