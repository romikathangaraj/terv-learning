import java.util.Scanner;

public class Example38 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0;i<n;i++) // i= n;i>=1;i--
        {
            for(int j=0;j<=n-i-1;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
