package Array_;

import java.util.Scanner;

public class max_min {
    public static int  max(int a[])
    {
        int max1=Integer.MIN_VALUE;

        for(int i=0;i<a.length;i++)
        {
            if(a[i]>max1)
            {
                max1=a[i];
            }

        }
        return  max1;
    }
    public static int  min(int a[])
    {
        int min1=Integer.MAX_VALUE;

        for(int i=0;i<a.length;i++)
        {
            if(a[i]<min1)
            {
                min1=a[i];
            }

        }
        return  min1;
    }

    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the Size of the array:");
        int n=s.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.print("=>"+" ");
            a[i]=s.nextInt();
        }
        System.out.println("Maximun number is:"+max(a));
        System.out.println("Minimum Number is:"+min(a));
    }
}
