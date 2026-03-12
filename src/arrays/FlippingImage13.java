package arrays;

import java.util.Arrays;

public class FlippingImage13 {
    public static void main(String[] args) {
        int[][] image = {{1,1,0,0},{1,0,0,1},{0,1,1,1},{1,0,1,0}};
        System.out.println(Arrays.deepToString(flipAndInvertImage(image)));
    }
    public static int[][] flipAndInvertImage(int[][] image) {
        int[][] newImage = new int[image.length][image.length];
        for(int i = 0; i<image.length;i++)
        {
            int k = 0;
            for(int j = image[i].length-1;j>=0;j--){
                newImage[i][k] = image[i][j];
                if(newImage[i][k] == 0)
                {
                    newImage[i][k] = 1;
                }
                else if(newImage[i][k] == 1)
                {
                    newImage[i][k] = 0;
                }
                k++;
            }
        }
        return newImage;
    }
}
