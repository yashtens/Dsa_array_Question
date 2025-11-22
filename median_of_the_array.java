package Array_;

import java.util.Scanner;

public class median_of_the_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("=>" + " ");
            a[i] = sc.nextInt();
        }
       if(n%2==1)
       {
           System.out.println(a[n/2]);
       }
       else {
           double med=(double) (a[n/2]+a[(n/2)-1])/2.0;
           System.out.println(med);
       }
       }

}
