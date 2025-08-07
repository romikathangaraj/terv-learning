
import java.util.Scanner;
class A{
    private String name;
    private int n;
    public void setName(String name)
    {
        this.name = name;
    }
    public String getName()
    {
        return name;
    }
    public void setN(int n)
    {
        this.n = n;
    }
    public int getN()
    {
        return n;
    }
}
public class Example59 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        A obj = new A();
        String a = sc.nextLine();
        int b = sc.nextInt();
        System.out.println();
        obj.setName(a);
        System.out.println(obj.getName());
        obj.setN(b);
        System.out.println(obj.getN());
    }
}
