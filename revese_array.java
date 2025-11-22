package Array_;

import java.util.Scanner;

public class revese_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.print("=>"+" ");
            a[i]=sc.nextInt();
        }
        int i=0;
        int j=n-1;
        while(i<j)
        {
            int temp=a[i];
            a[i]=a[j];
            a[j]=temp;
            i++;
            j--;
        }
        for(int k=0;k<n;k++)
        {
            System.out.print(a[k]+" ");
        }
        System.out.println();
        revesred(a,n);
    }
    public static void revesred(int a[],int n)
    {
        for(int i=n-1;i>=0;i--)
        {
            System.out.print(a[i]+" ");
        }
    }
}
