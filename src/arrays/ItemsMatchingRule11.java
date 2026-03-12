package arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ItemsMatchingRule11 {
    public static void main(String[] args) {
        List<List<String>> items = new ArrayList<>();
        items.add(Arrays.asList("phone", "blue", "pixel"));
        items.add(Arrays.asList("computer", "silver", "lenovo"));
        items.add(Arrays.asList("phone", "gold", "iphone"));
        String ruleKey = "color";
        String ruleValue = "silver";
        System.out.println(countMatches(items, ruleKey, ruleValue));
    }
    public static int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int count  = 0;
        for(int i = 0;i<items.size();i++)
        {
            if(ruleKey.equalsIgnoreCase("type") && items.get(i).get(0).equalsIgnoreCase(ruleValue))
            {
                count++;
            }
            if(ruleKey.equalsIgnoreCase("color") && items.get(i).get(1).equalsIgnoreCase(ruleValue))
            {
                count++;
            }
            if(ruleKey.equalsIgnoreCase("name") && items.get(i).get(2).equalsIgnoreCase(ruleValue))
            {
                count++;
            }
        }
        return count;
    }
}
