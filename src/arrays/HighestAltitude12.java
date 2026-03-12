package arrays;

public class HighestAltitude12 {
    public static void main(String[] args) {
        int[] gain = {-4,-3,-2,-1,4,3,2};
        System.out.println(largestAltitude(gain));
    }
    public static int largestAltitude(int[] gain) {
        int temp = 0;
        int max =0;
        for(int i=0;i< gain.length;i++)
        {
            temp += gain[i];
            if(temp>max)
            {
                max = temp;
            }
        }
        return max;
    }
}
