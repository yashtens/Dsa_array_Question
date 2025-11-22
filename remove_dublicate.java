package Array_;

import java.util.Scanner;

public class remove_dublicate {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.println("=>");
            a[i]=sc.nextInt();
        }
        dublicate(a);
    }
    public static void dublicate(int a[])
    {
        int n=a.length;
        int i=0;
        int j=0;
        int index=0;
        while(i<n)
        {
            a[index]=a[i];
            index++;
            while(j<n && a[i]==a[j])
            {
                j++;
            }
            i=j;
        }
        System.out.println(index);
    }
}
