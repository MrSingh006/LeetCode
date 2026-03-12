package random;

public class ReverseString {
    public static void main(String[] args) {
        String str = "reverse";
        StringBuilder sb1 = new StringBuilder(str);
        sb1.reverse();
        System.out.println("sb1 : "+sb1);
        char[] c = str.toCharArray();
        StringBuffer sb  =  new StringBuffer();
        for(int i=c.length-1; i>=0;i--)
        {
            sb.append(c[i]);
            System.out.println(c[i]);
        }
        System.out.println(sb);
    }
}
