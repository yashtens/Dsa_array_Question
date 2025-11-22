package Array_;

import java.util.Scanner;

public class target_in_array {
    public static int  target(int a[], int tar) {
        int loc = -1;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == tar) {
                loc = i;
            }
        }
        if (loc == -1) {
            return -1;
        } else {
            return loc;
        }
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
        int tar=s.nextInt();
        System.out.println(target(a,tar));
    }
}
