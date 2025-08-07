
import java.util.*;

public class Method {
    public void call(){
        System.out.println("your ticket has been booked");
    }
    public void call(String a)
    {
        System.out.println("you have booked "+a+" ticket");
    }
    public void call(int ticket, String booking)
    {
        System.out.println("you have booked seat no "+ticket+" which is "+booking);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Method a = new Method();
       int ticket  = sc.nextInt();
        String booking = sc.next();
        a.call();
        a.call(booking);
        a.call(ticket,booking);

    }
}
