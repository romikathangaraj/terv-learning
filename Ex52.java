public class Ex52 {
    public static void main(String[] args) {
        int[] arr = {3,2,4};
        int target = 6;
         int[] res = new int[arr.length];
        int val=0;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[i]+arr[j]==target)
                {
                    res[val++]=i;
                    res[val++]=j;
                }
            }
        }

        for(int i=0;i<res.length;i++)
        {
            System.out.print(res[i]);
        }

    }
}
