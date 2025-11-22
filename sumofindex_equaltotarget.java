package Array_;

import java.util.Scanner;

public class sumofindex_equaltotarget {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.println("=>");
            a[i]=sc.nextInt();
        }
        System.out.println("Enter the target Element:");
        int target= sc.nextInt();

        int i=0;
        int j=n-1;
       while(i<=j) {
           if (a[i] + a[j] == target) {
               System.out.print(i + " " + j);
               break;
           } else if (a[i] + a[j] > target){
               j--;
           }
           else
           {
               i++;
           }
       }
    }
}
