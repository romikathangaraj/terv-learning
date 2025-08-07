public class Example23 {
    public static void main(String[] args) {
        int i = 0;
        int sum = 0;
        do { 
            sum+=i;
            i+=2;
        } while (i<=50);
        System.out.println("sum is"+sum);
    }
}
