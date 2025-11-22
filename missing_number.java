package Array_;

import java.util.Scanner;

public class missing_number {
    public static  void missingNumber(int[] nums) {
        int sum=0;
        int n=nums.length;
        int x=0;
        for(int i=0;i<n;i++)
        {
            x+=i;
        }
        for(int i=0;i<nums.length;i++)
        {
            sum+=nums[i];
        }
        System.out.println("sum of array:"+sum);
        System.out.println("sum of digit:"+x);


    }

    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the Size of the array:");
        int n=s.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.print("=>"+" ");
            a[i]=s.nextInt();
        }
        missingNumber(a);
    }
}
