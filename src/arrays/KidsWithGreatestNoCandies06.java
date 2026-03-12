package arrays;

import java.util.ArrayList;
import java.util.List;

public class KidsWithGreatestNoCandies06 {
    public static void main(String[] args) {
        int[] candies = {4,2,1,1,2};
        int extraCandies = 1;
        System.out.println(kidsWithCandies(candies, extraCandies));
    }
    public static List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> candyList = new ArrayList<>(candies.length);
        for(int i =0;i<candies.length;i++)
        {
            int max = candies[i]+extraCandies;
            boolean flag = true;
            for(int j =0;j<candies.length;j++)
            {
                if(max<candies[j])
                {
                    flag=false;
                    break;
                }
            }
            candyList.add(i,flag);
        }
        return candyList;
    }
}
