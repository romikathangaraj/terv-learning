
import java.util.Scanner;

public class Exampe20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int answer = 1;
        int n = sc.nextInt();//5
        for(int i=n;i>0;i--)
        {
            answer*=i;//answer = answer*i;//5//20//60//120
        }
        System.out.println(answer);
    }
}
