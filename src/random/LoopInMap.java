package random;

import java.util.HashMap;
import java.util.Map;

public class LoopInMap {
    public static void main(String[] args)
    {
        Map<String,Integer> hm = new HashMap<>();
        hm.put("Apple",10);
        hm.put("Mango",20);
        hm.put("Banana",30);

        for(Map.Entry<String,Integer> entry : hm.entrySet())
        {
            System.out.println(entry.getKey()+ "="+entry.getValue());
        }

        for(String key : hm.keySet())
        {
            System.out.println("Key is : "+key);
        }

        for(Integer i : hm.values())
        {
            System.out.println("Values are: "+ i);
        }

    }
}
