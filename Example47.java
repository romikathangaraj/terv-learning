public class Example47 {
    class In{

        void display(){
            System.out.println("hello world");
        }
    }
    public static void main(String[] args) {
        Example47 o = new Example47();
        Example47.In a = o.new In();
        a.display();

    }
}
