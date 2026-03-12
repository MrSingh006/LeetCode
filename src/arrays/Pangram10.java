package arrays;

import java.util.HashMap;
import java.util.Map;

public class Pangram10 {
    public static void main(String[] args) {
        String sentence = "Super man";
        System.out.println(checkIfPangram(sentence));
    }
    public static boolean checkIfPangram(String sentence) {
        boolean flag = true;
        Map<Character,Integer> map = new HashMap<>();
        for(char c = 'a';c<='z';c++)
        {
            map.put(c,0);
        }
        char[] c = sentence.toCharArray();
        for(int i=0;i<c.length;i++)
        {
            if(map.containsKey(c[i]))
            {
                map.put(c[i],map.get(c[i])+1);
            }
        }
        System.out.println("update map : "+map);

        for(Integer i : map.values())
        {
            if(i == 0)
            {
                flag = false;
                break;
            }
        }
        System.out.println(map);
        return flag;
    }
}
