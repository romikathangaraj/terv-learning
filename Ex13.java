
import java.util.Scanner;

public class Ex13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the age");
        int a = sc.nextInt();
        if(a>18)
        {
            System.out.println("the person is adult");
        }
        else{
            System.out.println("the person is minor");
        }
    }
}
