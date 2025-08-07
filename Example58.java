abstract class Inner{

    public Inner() {
        System.out.println("hello");
    }
    abstract void show();


}
class Outer extends Inner{     
    Outer(String name)
    {
        super();
    }
    void show(){
        System.out.println("abstract method");
    }
}


public class Example58{
    public static void main(String[] args)
    {
        Outer a = new Outer("ronika");
        a.show();
    }
}