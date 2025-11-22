package Array_;

import java.util.Scanner;

public class second_largest {
    public static void second(int a[])
    {
        int n=a.length;
        for(int i=0;i<n-1;i++)
        {
            if(a[i]>=a[i+1])
            {
                int temp=a[i];
                a[i]=a[i+1];
                a[i+1]=temp;
            }
        }
        for(int i=0;i<n;i++)
        {
            System.out.print(a[i]+" ");
        }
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
        second(a);
    }
}
