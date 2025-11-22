package Array_;

import java.util.Scanner;

public class count_dublicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size of the Array:");
        int n = sc.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("=>" + " ");
            a[i] = sc.nextInt();
        }
        int max1=0;
        for(int i=0;i<n;i++)
        {
            max1=Math.max(max1,a[i]);
        }
        int fre[]=new int[max1+1];
        for(int i=0;i<n;i++)
        {
            fre[a[i]]++;
        }
        int count=0;
        for(int i=0;i<fre.length;i++)
        {
                System.out.print(fre[i]+" ");

        }
    }
}
