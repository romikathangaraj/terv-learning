import java.util.*;

public class Test3 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        for(int i=0;i<n-1;i++)
        {
            if(i!=0 && arr[i]== arr[i-1])
            {
                continue;
            }
            for(int j=i+1;j<n;j++)
            {
                if(arr[i]==arr[j])
                {
                    continue;
                }
                if(j!=i+1 && arr[j]==arr[j-1])
                {
                    continue;
                }
                System.out.print("("+arr[i]+" "+arr[j]+")"+" ");
            }
        }
    }
}
