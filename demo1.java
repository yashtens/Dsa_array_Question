package Array_;

import java.util.Scanner;

public class demo1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Entre the Size of the array:");
        int n= sc.nextInt();
        int a[]=new int[n];
        String b[]=new String[n];

        for(int i=0;i<n;i++)
        {
            System.out.println("=>");
            a[i]= sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            System.out.println("=>");
            b[i]= sc.nextLine();
        }
        for(int i=0;i<n;i++)
        {
            System.out.print(a[i]+" ");
        }
        for(int i=0;i<n;i++)
        {
            System.out.print(b[i]+" ");
        }
    }
}
