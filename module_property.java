package Array_;

import java.util.Scanner;

public class module_property {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        long sum=0;
        long sum1=0;
        long sum2=0;


        long mod=1000000007;
        for(int i=1;i<=n;i++)
        {
            //mode property
            sum=(sum%mod +i%mod)%mod;
            sum1=(sum1%mod * i%mod)%mod;
            sum2=(sum2%mod - i%mod+mod)%mod;
        }
        System.out.println(sum);
        System.out.println(sum1);
        System.out.println(sum2);
    }
}
