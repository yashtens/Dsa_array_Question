package Array_;

import java.util.Scanner;

public class search_element {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size of the Array:");
        int n = sc.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("=>" + " ");
            a[i] = sc.nextInt();
        }
        System.out.println("Enter the Element to search:");
        int r = sc.nextInt();
        System.out.println(sreach(a,r));
    }
    public static int sreach(int a[],int r) {
        int loc = -1;
        for (int i = 0; i <a.length; i++) {
            if (a[i] == r) {
               return loc = i;

            }
        }
        return loc;
    }

}
