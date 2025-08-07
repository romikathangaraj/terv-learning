
class Man implements Runnable {
    public void run() {
        System.out.println("hello from Man");
    }
}

class Sample extends Thread {
    public void run() {
        System.out.println("hello from Sample");
    }
}

public class Mains {
    public static void main(String[] args) {
        Man t1 = new Man();
        Thread t3 = new Thread(t1);  // Wrap Runnable in a Thread
        t3.start();  // ✅ Correct thread object

        Sample t2 = new Sample();
        t2.start();  // ✅ Thread object directly
    }
}
