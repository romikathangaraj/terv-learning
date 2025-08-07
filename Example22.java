
public class Example22 {
    public static void main(String[] args) {
        
    String a = "offico";
    String b = a.toLowerCase();
    int left = 0;
    int right = b.length()-1; //9-1=8


    while(left<=right)
    {
        if(b.charAt(left)!=b.charAt(right))
        {
            System.out.println("not a palindrome");
            return;
        }

        right--;
        left++;
    }
    System.out.println("palindrome");
}
}
