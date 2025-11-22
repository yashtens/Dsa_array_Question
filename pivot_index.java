package Array_;
import java.util.*;
public class pivot_index {
    public void pi_index(int a[])
    {
        int leftsum=0;
        int sum=0;
        for(int i=0;i<a.length;i++)
        {
            sum+=a[i];
        }
        for(int i=0;i<a.length;i++)
        {
            if(leftsum==sum-leftsum-a[i])
            {
                System.out.println("the pivot index is:"+i);
            }
            else{
                leftsum+=a[i];
            }
        }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.print("=>");
            a[i]=sc.nextInt();
        }
        pivot_index p=new pivot_index();
        p.pi_index(a);
    }
}
