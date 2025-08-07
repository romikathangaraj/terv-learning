import java.util.*;
public class Test4 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        for(int i=1;i<=10;i++)
        {
            if(i%2==0)
            {
                sum+=i*10;
            }
        }
        System.out.print(sum);
    }
}
