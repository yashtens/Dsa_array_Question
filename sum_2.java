package Array_;

import java.util.Scanner;

public class sum_2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.print("=>");
            a[i]=sc.nextInt();
        }
        int target= sc.nextInt();
        sum_equal_target(a,target);
    }
    public static void sum_equal_target(int a[],int target)
    {
        int n=a.length;
        int i=0;
        int j=n-1;
        while(i<j)
        {
            if(a[i]+a[j]==target)
            {
                System.out.println("["+i+","+j+"]");
                break;
            }
            else if(a[i]+a[j]<target)
            {
                i++;
            }
            else {
                j--;
            }
        }
    }
}
