package Array_;

import java.util.Scanner;
//First way to solve the this problem
public class second_smallest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.print("=>"+" ");
            a[i]=sc.nextInt();
        }
        System.out.println();

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(a[i]<a[j])
                {
                    int temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                }
            }
        }
        System.out.println("samllest:"+a[0]+" "+"Second samllest is:"+a[1]);
        second(a,n);
    }

    //Second way to solve this problem

    public static void second(int a[],int n)
    {
        int min=Integer.MAX_VALUE;
        int secmin=Integer.MAX_VALUE;
        for(int i=0;i<n;i++)
        {
            if(a[i]<min)
            {
                secmin=min;
                min=a[i];
            }
            else if(a[i]>min && a[i]< secmin)
            {
                secmin=a[i];
            }
        }
        System.out.println(min);
        System.out.println(secmin);
    }
}
