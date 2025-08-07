
import java.util.Scanner;

public class Example17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your choice");
        int choice = sc.nextInt();
        switch(choice)
        {
            case 1:
            System.out.println("sunday");
            break;
            case 2:
            System.out.println("mon");
            break;
            case 3:
            System.out.println("tue");
            break;
              case 4:
            System.out.println("wednesday");
            break;
              case 5:
            System.out.println("thursday");
            break;
              case 6:
            System.out.println("friday");
            break;
               case 7:
            System.out.println("satday");
            break;
            default:
            System.out.println("invalid choice");
        }
    }
}
