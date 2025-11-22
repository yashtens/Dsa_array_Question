package Array_;

import java.util.Scanner;

public class leetcode_204 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(countPrimes(n));
    }
    public static int countPrimes(int n) {
        int a[]=new int [n+1];
        if(a.length==1)
        {
            return 0;
        }

        for(int i=0;i<=n;i++)
        {
            a[i]=1;
        }
        a[0]=0;
        a[1]=0;
        for(int i=4;i<=n;i+=2)
        {
            a[i]=0;
        }
        for(int i=3;i<=n;i+=2)
        {
            if(a[i]==1)
            {
                for(int j=i*i;j<=n;j+=2)
                {
                    a[j]=0;
                }
            }
        }
        int count=0;
        for(int i=0;i<=n;i++)
        {
            if(a[i]==1)
            {
                count++;
            }
        }
        return count;
    }
}
