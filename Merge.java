public class Merge{
    public static void main(String[] args) 
    {
        int[] arr1 = {2,3,4,5};
        int[] arr2 = {1,2,9,10};
        int n = arr1.length;
        int m = arr2.length;
        int[] newArr = new int[n+m];
        int left = 0;
        int right = 0;
        int index =0;
        while(left<n && right<m)
        {
            if(arr1[left]<=arr2[right])
            {
                newArr[index]=arr1[left];
                index++;
                left++;
            }
            else
            {
                newArr[index]=arr2[right];
                index++;
                right++;
            }
        }
        while(left<n)
        {
            newArr[index]=arr1[left];
            left++;
        }
        while(right<m)

        {
            newArr[index]=arr2[right];
            index++;
            right++;
        }
        for(int i=0;i<newArr.length;i++)
        {
            System.out.print(newArr[i]+" ");
        }
    }
}