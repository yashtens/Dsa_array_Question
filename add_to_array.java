package Array_;

import java.util.Scanner;

public class add_to_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("=>" + " ");
            a[i] = sc.nextInt();
        }
        int k= sc.nextInt();
        int sum=0;
        for(int i=0;i<n;i++)
        {
            sum=sum+a[i];
        }
        sum=sum+k;
        System.out.println(sum);
    }
}
