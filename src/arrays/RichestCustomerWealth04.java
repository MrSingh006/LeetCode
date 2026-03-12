package arrays;

public class RichestCustomerWealth04 {
    public static void main(String[] args) {
        int[][] accounts = {{1,5},{7,3},{3,5}};
        System.out.println(maximumWealth(accounts));
    }
    public static int maximumWealth(int[][] accounts) {
        int max = 0;
        int temp;
        for(int i = 0;i<accounts.length;i++)
        {
            temp = 0;
            for(int j = 0;j<accounts[i].length;j++)
            {
                temp += accounts[i][j];
            }
            if(temp>max)
            {
                max = temp;
            }
        }
        return max;
    }
}
