package arrays;

import java.util.HashMap;
import java.util.Map;

public class GoodPairs07 {
    public static void main(String[] args) {
        int[] nums ={1,2,3,1,1,3};
        System.out.println(numIdenticalPairs(nums));
        System.out.println("Using Map : "+numIdenticalPairsUsingMap(nums));
    }
    public static int numIdenticalPairs(int[] nums) {
        int count =0;
        for(int i=0;i<nums.length;i++)
        {
            for(int j=i+1;j<nums.length;j++)
            {
                if (nums[i] ==nums[j])
                {
                    count++;
                }
            }
        }
        return count;
    }

    // Using hashMap
    public static int numIdenticalPairsUsingMap(int[] nums) {
        Map<Integer, Integer> hm = new HashMap<>();
        int count = 0;
        for(int match : nums)
        {
//            'getOrDefault' this method gets the value from map whose key is present.
            int matchCount = hm.getOrDefault(match,0);
            count += matchCount;
//            "matchCount+1" increse the counter by 1 for which value is already present.
            hm.put(match,matchCount+1);
        }
        return count;
    }
}
