package Array_;

import java.util.Scanner;

public class set_color {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.print("=>");
            a[i]=sc.nextInt();
        }
        sorted(a);
    }
    public static void sorted(int a[])
    {
        int n=a.length;
        int index=0;
        for(int i=0;i<n;i++)
        {
            if(a[i]==0)
            {
                a[index++]=a[i];
            }
            else if(a[i]<2)
            {
                a[index++]=a[i];
            }
            else{
                a[index++]=a[i];
            }
        }

        for(int i=0;i<n;i++)
        {
            System.out.print(a[i]+" ");
        }
    }
}
