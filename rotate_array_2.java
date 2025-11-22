package Array_;

import java.util.Scanner;

public class rotate_array_2 {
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
        int k=sc.nextInt();
        reveseleft(a,k);
        for(int i=0;i<n;i++)
        {
            System.out.print(a[i]+" ");
        }
    }
    public static void revese(int a[],int i,int j)
    {
        i=0;
        j=a.length-1;
        while(i<j) {
            int temp = a[i];
            a[i] = a[j];
            a[j] = temp;
            i++;
            j--;

        }
    }
    public static void reveseleft(int a[],int k)
    {
        int n=a.length;
        k=k%n;
        revese(a,0,k-1);
        revese(a,k,n-1);
        revese(a,0,n-1);
    }

}
