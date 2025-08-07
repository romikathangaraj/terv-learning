
import java.util.Scanner;

public class Codechef1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of minutes");
        int x = sc.nextInt();
        System.out.println("enter the wrong submissions");
        int wrong = sc.nextInt();
        int result = wrong*10+x;
        System.out.println("the final time is "+result);

    }
}
