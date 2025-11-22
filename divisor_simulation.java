package Array_;

import java.util.Scanner;

public class divisor_simulation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int N=100001;
        int sum_of_divisor[]=new int[N];
        for(int i=1;i<N;i++)
        {
            for(int j=i*2;j<N;j+=i)
            {
                sum_of_divisor[j]+=i;
            }
        }
       int t=sc.nextInt();
        while (t>0)
        {
            int n=sc.nextInt();
            t--;
            System.out.println(sum_of_divisor[n]);

        }

    }

}
