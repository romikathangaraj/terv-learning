import java.util.*;
public class Ex50{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String a =sc.nextLine();
        String b = sc.nextLine();
        int c = sc.nextInt();

        Single o = new Single(a,b,c);
        o.display();
    }
}
class Single{
    String employeeid;
    String name;
    int salary;

    public Single(String  a,String b,int c) {
        employeeid = a;
        name = b;
        salary = c;
    }
    public void display(){
        System.out.println("name :"+employeeid+"and"+name+"salary"+salary);
    }
    
}