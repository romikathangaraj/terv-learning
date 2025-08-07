public class Example46{
    public void display(int age){
        // int n = 5;
        // for(int i=1;i<=5;i++)
        // {
        //     for(int j=1;j<=n-i;j++)
        //     {
        //         System.out.print("-");
        //     }
        //        for(int j=1;j<=i;j++)
        //     {
        //         System.out.print("*");
        //     }
        //     System.out.println();

        if(age>18)
        {
            System.out.println("eligible to vote");
        }
        else{
            System.out.println("not eligible to vote");
        }
        }
    public static void main(String[] args) {
        Example46 a = new Example46();
        int age = 18;
        a.display(age);

    }
}