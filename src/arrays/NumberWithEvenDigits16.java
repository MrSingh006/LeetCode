package arrays;

public class NumberWithEvenDigits16 {
    public static void main(String[] args) {
        int[] nums = {555,901,482,1771};
        System.out.println(findNumbers(nums));
    }
    public static int findNumbers(int[] nums) {
        int count = 0;
        for(int i : nums)
        {
            if(String.valueOf(i).length() %2 ==0)
            {
                count++;
            }
        }

        return count;
    }

}
