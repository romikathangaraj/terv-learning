import java.util.*;
public class Test2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int sum=0;
        int value = 0;
        int count = 0;
        for(int i=0;i<n-2;i++)
        {
            sum+=arr[i];
            value = 0;
            for(int j=i+2;j<n;j++)
            {
                value+=arr[j];
            }
            if(sum==value)
            {
                System.out.print("element index  is "+(i+1)+" ");
                count++;
            }
        }
        System.out.println();
        System.out.print("count is " +count);
    }
}
