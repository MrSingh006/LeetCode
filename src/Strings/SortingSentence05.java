package Strings;

import java.util.Arrays;

public class SortingSentence05 {
    public static void main(String[] args) {
        String s = "is2 sentence4 This1 a3";
        System.out.println(sortSentence(s));
    }
    public static String sortSentence(String s) {
        String[] str = new String[s.length()];
        StringBuilder sb = new StringBuilder();
        int startIndex = 0;
        int pos = 0;
        for(int i =0; i<s.length();i++)
        {
            if(s.charAt(i) == ' ')
            {
                pos = Integer.parseInt(String.valueOf(s.charAt(i-1)));
                str[pos] = s.substring(startIndex,i-1);
                startIndex = i+1;
            }
            else if(i == s.length()-1)
            {
                pos = Integer.parseInt(String.valueOf(s.charAt(s.length()-1)));
                str[pos] = s.substring(startIndex,i);
            }
        }
        for(String s1 : str)
        {
            if(s1 != null)
            {
                sb.append(s1);
                sb.append(" ");
            }

        }
        return sb.toString().trim();
    }
}
