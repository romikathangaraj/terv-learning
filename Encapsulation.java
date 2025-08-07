
class java{
    private String name ="java";
     protected void method1(){
        System.out.println("protected");
    }
    public void method2(){
        System.out.println("public");
    }
    public void setName()
    {
        this.name = "java";
    }
  public String getName()
  {
    return name;
  }
}

public class Encapsulation {

   
    public static void main(String[] args) {
    java a = new java();
    a.method1();
    a.method2();
    a.setName();
    System.out.println(a.getName());
    }
}
