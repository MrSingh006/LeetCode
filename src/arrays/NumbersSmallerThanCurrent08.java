package arrays;

import java.util.Arrays;

public class NumbersSmallerThanCurrent08 {
    public static void main(String[] args) {
        int[] nums = {8,1,2,2,3};
        System.out.println(Arrays.toString(smallerNumbersThanCurrentleetcode(nums)));
    }
    public static int[] smallerNumbersThanCurrent(int[] nums) {
        int[] arr  = new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            int count =0;
            for(int j= 0; j<nums.length;j++)
            {
                if(nums[i]>nums[j])
                {
                    count++;
                }
            }
            arr[i] = count;
        }
        return arr;
    }

//    leetcode solution
public static int[] smallerNumbersThanCurrentleetcode(int[] nums) {
    int[] buck = new int[101];

    /*insert how many times that number occurs and the number is index of buck array
     for eg. 8 occurs 1 time so at index 8 we insert 1 and 2 occurs 2 times so at
     index 2 we insert 2*/
    for(int i=0; i<nums.length; i++) {
        buck[nums[i]] +=1;
    }

    System.out.println("Buck is : "+Arrays.toString(buck));

    for(int j=1; j<= 100; j++) {
        buck[j] += buck[j-1];
    }

    System.out.println("Buck  j : "+Arrays.toString(buck));

    for(int k=0; k< nums.length; k++) {
        int pos = nums[k];
        nums[k] = pos==0 ? 0 : buck[pos-1];
    }

    System.out.println("final n : "+Arrays.toString(nums));

    return nums;
}
}
