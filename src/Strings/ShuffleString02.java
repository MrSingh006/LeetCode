package Strings;

public class ShuffleString02 {
    public static void main(String[] args) {
        String s = "codeleet";
        int[] indices = {4,5,6,7,0,2,1,3};
        System.out.println(restoreString(s,indices));
        System.out.println(restoreStringOptimized(s,indices));
    }
    public static String restoreString(String s, int[] indices) {
        char[] c = s.toCharArray();
        char[] cNew = new char[c.length];
        StringBuilder sb  = new StringBuilder();
        for(int i = 0; i< indices.length;i++)
        {
            cNew[indices[i]] = c[i];
        }
        for(char c1 : cNew)
        {
            sb.append(c1);
        }
        return sb.toString();
    }
    
    // More optimized solution
    public static String restoreStringOptimized(String s, int[] indices) {
        char[] c = new char[s.length()];
        StringBuilder sb  = new StringBuilder();
        for(int i = 0; i< indices.length;i++)
        {
            c[indices[i]] = s.charAt(i);
        }
        sb.append(c);
        return sb.toString();
    }
}
