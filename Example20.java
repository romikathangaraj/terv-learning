import java.util.Scanner;

public class Example20 {

    private int fact(int n)
    {
        if(n==1)
        {
            return 1;
        }
        return n*fact(n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Example20 a = new Example20();
        int n = sc.nextInt();
        int result = a.fact(n);
        System.out.println(result);
    }
}
