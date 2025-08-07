
import java.util.Scanner;

public class Ex7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int number = sc.nextInt();
        String result = ((number>0)?"positive":"negative");
        System.out.println(result);
    }
}
