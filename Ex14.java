
import java.util.Scanner;

public class Ex14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int a = sc.nextInt();
        if(a%2==0)
        {
            if(a>=1 && a<=50)
            {
                System.out.println(" not wierd");
            }
            else if(a>50&&a<=100)
            {
                System.out.println("wierd");
            }
            else{
                System.out.println("not wierd");
            }
        }
        else{
            System.out.println("wierd");
        }
    }
}
