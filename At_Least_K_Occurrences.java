package Array_;
import java.util.Scanner;

public class At_Least_K_Occurrences {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.print("=>");
            a[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        fre(a,k);
    }
    public static void fre(int a[],int k)
    {
        int n=a.length;
        int max=a[0];
        for(int i=0;i<n;i++)
        {
            max=Math.max(max,a[i]);
        }
        int fre1[]=new int[max+1];
        for(int i=0;i<n;i++)
        {
            fre1[a[i]]++;
        }
       for(int i=0;i<n;i++)
       {

              System.out.print(fre1[a[i]]+" ");
       }
    }
}
