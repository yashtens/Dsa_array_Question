package Array_;

import java.util.Scanner;

public class divisor_seive {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the length of the array");

        int n=sc.nextInt();
        int count_divisor[]=new int[n];
        int sum_of_divisor[]=new int[n];
        for(int i=1;i<n;i++)
        {
            for(int j=i;j<n;j+=i)
            {
                count_divisor[j]++;
                sum_of_divisor[j]+=i;
            }
        }
        for(int i=0;i<n;i++)
        {
            System.out.println(i+"->"+count_divisor[i]+" ");
        }
        System.out.println();
        for(int i=0;i<n;i++)
        {
            System.out.println(i+"->"+sum_of_divisor[i]+" ");
        }

    }
}
