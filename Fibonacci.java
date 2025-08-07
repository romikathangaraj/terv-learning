import java.util.*;
public class Fibonacci {
    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    int fib1=0;
    int fib2 = 1;
    int i=1;
    int n = sc.nextInt();
            System.out.println(fib1);
            System.out.println(fib2);
            int fib3 = 0;
 
    do { 

           fib3 = fib1+fib2;
           fib1 = fib2;
           fib2 = fib3;
        i++;
           System.out.println(fib3);
        
    } while (fib1+fib2<=n);
 

        
    }

}
