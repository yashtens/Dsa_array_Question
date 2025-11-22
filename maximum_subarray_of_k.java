package Array_;

import java.util.Scanner;

public class maximum_subarray_of_k {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.println("=>");
            a[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        subarray_ofsizek(a,k);
    }
   public static  void  subarray_ofsizek(int a[],int k)
   {
       int n=a.length;
       int i=0;
       int sum=0;
       int ans=0;
       while(i<k)
       {
           sum+=a[i];
           i++;
       }
       ans=Math.max(ans,sum);
       while(i<n)
       {
           sum+=a[i];
           sum-=a[i-k];

           ans=Math.max(ans,sum);
           i++;
       }
       System.out.println("The maximum subarray sum is:"+ans);
   }
}
