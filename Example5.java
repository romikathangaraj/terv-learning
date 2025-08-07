
import java.util.Scanner;

public class Example5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the principal amount");
        int a = sc.nextInt();
        System.out.println("enter the no of years");
        int b = sc.nextInt();
        System.out.println("enter the rate of interest");
        float c = sc.nextFloat();
        float si = a*b*c/100;
        System.out.println("the simple interest is :"+si);
    }
}
