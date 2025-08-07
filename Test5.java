import java.util.*;

public class Test5 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        int value = 1;
        for(int i=1;i<=n;i++)
        {
            sum+=n*value;
            value+=2;
        }
        System.out.print(sum);
    }
}
