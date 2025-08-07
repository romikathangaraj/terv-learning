import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();  // Read the number
        int original = a;
        int count = 0;

        // Step 1: Count the number of digits
        int temp = a;
        while (temp > 0) {
            count++;
            temp /= 10;
        }

        // Step 2: Calculate the Armstrong sum
        int sum = 0;
        temp = a;
        while (temp > 0) {
            int digit = temp % 10;
            sum += Math.pow(digit, count);  // Raise each digit to the power of count
            temp /= 10;
        }

        // Step 3: Compare sum with original number
        if (sum == original) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}
