import java.util.ArrayList;

public class Ex54 {
    public static void main(String[] args) {
        int[] num ={3,0,11,7,3};
        int target = 10;
        int left = 0;
        int right = num.length-1;
        ArrayList<Integer> a = new ArrayList<>();
        while(left<=right)
        {
            if(num[left]+num[right]==target)
            {
                a.add(left);
                a.add(right);
                break;
            }
            else if((num[left]+num[right])>target)
            {
                right--;
            }
            else{
                left++;
            }
        }
        for(int x : a)
        {
            System.out.println(x);
        }
    }
}
