public class Exceeption2 extends Thread {
    public void run(){
        try {
           
            for(int i=0;i<5;i++)
            {
                 Thread.sleep(5000);
                System.out.println(i+""+Thread.currentThread().getName());
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        Exceeption2 obj = new Exceeption2();
        obj.start();
        try {
            obj.join();
        } catch (Exception e) {
        }
        Exceeption2 obj2 = new Exceeption2();
        obj2.start();
    }
}
