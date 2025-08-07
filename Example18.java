import java.util.Scanner;

public class Example18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("enter 1 for electronics and enter 2 for clothing");
        int choice1 = sc.nextInt();
        switch(choice1)
        {
            case 1:
            System.out.println("you selected electronics");
            System.out.println("enter 1 for mobile and 2 for laptop");
            int choice2 = sc.nextInt();
            switch(choice2)
            {
                case 1:
                System.out.println("you selected mobile");
                break;
                case 2:
                System.out.println("you selected laptop");
                break;
                default:
                System.out.println("invalid electronics");
            }
            break;
            case 2:
            System.out.println("you selected clothing");
            System.out.println("enter 1 for shirt and 2 for jean");
            int choice3 = sc.nextInt();
            switch (choice3) {
                case 1 :
                    System.out.println("you selected shirt");
                    break;
               case 2:
               System.out.println("you selected jean");
               break;
               default:
               System.out.println("your cloth is not listed here");

            }
            break;
            default:
            System.out.println("wrong choice");

        }
    }
}
