package Array_;

import java.util.Scanner;

public class rotation_of_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size of the Array:");
        int n = sc.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("=>" + " ");
            a[i] = sc.nextInt();
        }
        System.out.println("Enter the time to rotate the array:");
        int r = sc.nextInt();
        int revsred[]=new int[n];
        r=r%n;
        for(int i=0;i<n;i++)
        {
            int newindex=(i-r);
            if(newindex < 0)
            {
                newindex+=n;
            }
            revsred[newindex]=a[i];
        }
        for(int i=0;i<n;i++)
        {
            System.out.print(revsred[i]+" ");
        }
    }
}
