package Array_;

import java.util.Scanner;

public class diffrence_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.print("=>");
            a[i]=sc.nextInt();
        }
        int diff []=new int[n+1];
        System.out.println("enter the size of the loop:");
        int q=sc.nextInt();
        for(int i=0;i<q;i++)
        {
            int left=sc.nextInt();
            int right=sc.nextInt();
            int val=sc.nextInt();

            diff[left]+=val;
            diff[right+1]-=val;
        }
        int sum=0;
        for(int i=0;i<n;i++)
        {
            sum+=diff[i];
            System.out.println(sum+a[i]+" ");
        }
    }
}
