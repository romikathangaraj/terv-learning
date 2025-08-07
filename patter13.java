public class patter13 {
    public static void main(String[] args) {
        int n = 5;                                  

        for(int i=1; i<=n; i++) {
            for(int j=1; j<=n-i; j++) {
                System.out.print(" ");
            }                                           


            for(int j=1; j<=i; j++) {
                for(int k=1; k<=j; k++) {
                    System.out.print(j + " ");
                }

            }
            System.out.println();











            }                   

}
    }

