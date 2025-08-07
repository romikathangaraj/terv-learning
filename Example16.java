
import java.util.Scanner;

public class Example16 {
    public static void main(String[] args) {
        String username = "romika";
        String password = "HR@200217";
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the username");
        String a = sc.nextLine();
        System.out.println("enter the password");
        String b = sc.nextLine();
        if(username.equals(a) && password.equals(b))
        {
            System.out.println("you unlocked the door to my heart");
        }
        
    }
}
