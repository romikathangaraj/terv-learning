
import java.util.*;

public class Ex53 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of elements");
        int n = sc.nextInt();
        ArrayList<Integer> x = new ArrayList<>();
        int[] a = new int[n];
        System.out.println("enter the target vallues");
        int target = sc.nextInt();
        System.out.println("enter the array elements");
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        for(int i=0;i<a.length;i++)
        {
            for(int j=i+1;j<a.length;j++)
            {
                if(a[i]+a[j]==target)
                {
                    x.add(i);
                    x.add(j);
                }
            }
        }
        int[] res = new int[x.size()];
        for(int i=0;i<res.length;i++)
        {
            res[i++]=x.get(i);
        }
        for(int i=0;i<res.length;i++)
        {
            System.out.print(res[i]+",");
        }
    }
}
