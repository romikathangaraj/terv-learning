import  java.util.*;
public class Example57{
    
    public static void main(String[] args)// n =2->row, m=3->column total elements = 6 elements 00 01 02
    //10 11 12
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the rows");
        int row = sc.nextInt();
        System.out.println("enter the columns");
        int column = sc.nextInt();
        int[][] arr = new int[row][column];
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<column;j++)
            {
                arr[i][j] = sc.nextInt();
            
            }
            
        }

           for(int i=0;i<row;i++)
        {
            for(int j=0;j<column;j++)
            {
               System.out.print(arr[i][j]);
            
            }
            System.out.println();
        }


    }
}