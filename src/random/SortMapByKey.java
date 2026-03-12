package random;

import java.util.*;
import java.util.stream.Collectors;

public class SortMapByKey {
    public static void main(String[] args) {
        Map<String,String> map = new HashMap<>();
        map.put("DBZ","Goat");
        map.put("Naruto","Best");
        map.put("Bleach","OP");

        List<String> strings = new ArrayList<>(map.keySet());
        Collections.sort(strings);
        System.out.println(strings);

        // looping map
        for(Map.Entry<String, String> entry : map.entrySet())
        {
            entry.getKey();
            entry.getValue();
        }
        //ascending order
        Map<String,String> ascMap = map.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1,e2)->e1,
                        LinkedHashMap::new));
        System.out.println("Asc map is : "+ascMap);

        //descending order

        Map<String, String> descMap = map.entrySet().stream()
                .sorted(Map.Entry.<String,String>comparingByKey().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new));
        System.out.println("Desc map is : "+descMap);

    }
}
