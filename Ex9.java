
import java.util.Scanner;

public class Ex9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number1");
        int a = sc.nextInt();
        System.out.println("enter the number 2");
        int b = sc.nextInt();
        if(a!=b)
        {
            a = a+b;
            b = a-b;
            a = a-b;
        }
        System.out.print("the value of a is :"+a+"the value of b is "+b);
    }
}
