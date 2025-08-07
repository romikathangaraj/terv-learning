import java.util.Scanner;

public class Example42 {
    public static void main(String[] args) {
      
        Scanner sc = new Scanner(System.in);
        System.out.println("enter rows");
        int m = sc.nextInt();
        System.out.println("enter columns");
        int n = sc.nextInt();
          int[][] a = new int[m][n];
               System.out.println("enter the value");
        for(int i=0;i<m;i++)
        {
       
            for(int j=0;j<n;j++)
            {
                a[i][j] = sc.nextInt();
            }
        }

        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(i==0||j==0||i==m-1||j==n-1)
                {
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
