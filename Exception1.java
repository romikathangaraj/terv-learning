public class Exception1 {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        try {
            int c = a/b;
            System.out.println(c);
   
           
        } catch (ArithmeticException e) {
            System.out.println("exception"+e);

        }
        try {
             String x = null;
             if(x.equals("app"))
            {
                        
                System.out.println("success");
            }
            
        } 
        catch (NullPointerException e) {
            System.out.println("exception"+e);

        }
    }
    
}
