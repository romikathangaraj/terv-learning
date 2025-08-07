class Over{

    public void display(){
        System.out.println("hello");
    }
}


public class overriding extends Over {
     public void display(){
            System.out.println("hello world");
        }
    public static void main(String[] args) {
        Over r =new Over();
        overriding a = new overriding();
        r.display();
       a.display();
    }
    
}
