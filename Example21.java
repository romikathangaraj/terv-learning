public class Example21 {
    public static void main(String[] args) {
        int n = 123;
        int temp = n;
        int rev = 0;
        while(n!=0)
        {
            int rem = n%10;
            rev = rem+rev*10;
            n/=10;
        }
        if(rev==temp)
        {
            System.out.println("palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }
        System.out.println(rev);
    }
}
