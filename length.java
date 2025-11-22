package Array_;

import java.util.Scanner;

public class length {
    public static  void chane(int a[],int b)
    {
        System.out.println(a.length);
        a[0]=20;
        a[3]=30;
        b=30;

    }
    public static void main(String[] args) {
        int a[]=new int[4];
        Scanner sc=new Scanner(System.in);
        int b=20;
        for(int i=0;i<a.length;i++)
        {
            System.out.print("=>"+" ");
            a[i]= sc.nextInt();
        }
        for(int j : a)
        {
            System.out.print(j+" ");
        }
        System.out.println("length of array="+a.length);
        System.out.println(b);
        System.out.println(a[0]);
        chane(a,b);
    }
}
