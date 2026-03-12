package arrays;

import java.util.Arrays;

public class ShuffleTheArray05 {
    public static void main(String[] args) {
        int[] nums = {1,1,2,2};
        int n = 2;
        System.out.println(Arrays.toString(shuffle(nums, n)));
    }
    public static int[] shuffle(int[] nums, int n) {
        int[] arr = new int[nums.length];
        for(int i=0;i<n;i++)
        {
            arr[i*2] = nums[i];
            arr[i*2+1] = nums[n+i];
        }
        return arr;
    }
}
