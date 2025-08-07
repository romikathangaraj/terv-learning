

public class rotate {
    public static void main(String[] args) {
        int[] arr = {1,2,4,5};
        int k = 2;
        int n = arr.length;
        int[] res = new int[n];
        for(int i=0;i<arr.length;i++)
        {
            res[(i+k+n)%n]=arr[i];
        }
          for(int i=0;i<arr.length;i++)
        {
           System.out.print(res[i]+" ");
        }

    }
}
