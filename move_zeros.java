package Array_;

import java.util.Scanner;

public class move_zeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("=>" + " ");
            a[i] = sc.nextInt();
        }
        int j = 0;
        int i = 0;
        while (j < n) {
            if (a[j] != 0) {
                a[i] = a[j];
                i++;
            }
            j++;
        }
        while (i < n) {
            a[i] = 0;
            i++;
        }
        for (int k = 0; k < n; k++) {
            System.out.print(a[k] + " ");
        }
    }
}

