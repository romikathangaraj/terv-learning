// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
public class FindDuplicateEasy {
    public static void main(String[] args) {
    
    //write your code from here...
    
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[] arr = new int[n];
    boolean z = true;
    for(int i=0;i<n;i++)
    {
        arr[i]=sc.nextInt();
        
    }
    Arrays.sort(arr);
    for(int i=0;i<arr.length;i++)
    {
        if(arr[i]==arr[i+1])
        {
            System.out.print(arr[i]);
            z = false;
            break;
        }
    }
    if(z)
    {
        int value = -1;
        System.out.println(value);
    }

    // int[] y = new int[100];
    // int index=0;
    // for(int i=0;i<arr.length;i++)
    // {
    //     y[arr[i]] = y[arr[i]]+1;
    //     index++;
    // }
    // for(int i=0;i<=index;i++)
    // {
    //     if(y[i]>=2)
    //     {
    //         System.out.println(i); 
    //         z = false;
    //         break;
    //     }
    // }
    // if(z)
    // {
    //     int value = -1;
    //     System.out.println(value);
    // }
}
}
