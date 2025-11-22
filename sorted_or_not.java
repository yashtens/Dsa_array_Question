package Array_;

import java.util.Scanner;

public class sorted_or_not {
    public static int sorted(int a[])
    {
        for(int i=0;i< a.length-1;i++)
        {
            if(a[i]>a[i+1])
            {
                return -1;
            }
        }
        return 1;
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
        if(sorted(a)==1)
        {
            System.out.println("Array is sorted:");
        }
        else
        {
            System.out.println("Array is not Sorted:");
        }
    }
}
