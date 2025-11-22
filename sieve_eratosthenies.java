package Array_;

import java.util.Scanner;

public class sieve_eratosthenies {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n+1];
        for(int i=0;i<=n;i++)
        {
            a[i]=1;
        }
        a[1]=0;
        a[0]=0;
        for(int i=4;i<=n;i+=2)
        {
            a[i]=0;
        }

        for(int i=3;i<=n;i+=2)
        {
            if(a[i]==1)
            {
                for(int j=i*i;j<=n;j=j+i)
                {
                    a[j]=0;
                }
            }
        }
       for(int i=0;i<=n;i++)
       {
           if(a[i]==1)
           {
               System.out.print(i+" ");
           }
       }
    }
}
