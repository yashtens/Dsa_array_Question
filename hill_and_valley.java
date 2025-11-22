package Array_;

import java.util.Scanner;

public class hill_and_valley {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n+1];
        for(int i=0;i<=n;i++)
        {
            System.out.print("=>");
            a[i]=sc.nextInt();
        }
        System.out.println(valley(a));
    }

    public static int valley(int nums[]) {
        int n = nums.length;
        int count = 0;
        int j = 1;
        int i = j - 1;
        while (j < n - 1) {
            if (nums[j] == nums[j + 1]) {
                j++;
            } else if (nums[j] > nums[i] && nums[j] > nums[j + 1]) {
                count++;
            } else if (nums[j] < nums[i] && nums[j] < nums[j + 1]) {
                count++;
            }
            j++;

        }
        return count;
    }
}


