package Array_;

import java.util.Scanner;

public class prefix_sum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Size of the array:");
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.print("=>");
            a[i]=sc.nextInt();
        }
        //[1,3,6,10,15]
        pre_sum(a);
    }
    public static void pre_sum(int a[])
    {
        int n=a.length;
        int cursum=a[0];

        int index=0;
        int sum=0;
        a[index++]=cursum;
        for(int i=1;i<n;i++)
        {
           sum=cursum+a[i];
           if(sum>cursum)
           {
               cursum=sum;
           }
            a[index++]=cursum;
        }
        for(int i:a)
        {
            System.out.print(i+" ");
        }
    }
}
