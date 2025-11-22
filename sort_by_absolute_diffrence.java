package Array_;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class sort_by_absolute_diffrence {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.print("=>");
            a[i]=sc.nextInt();
        }
        int tar= sc.nextInt();
        sortby(a,tar);
    }
    public static void sortby(int a[],int tar)
    {
        int n=a.length;
        ArrayList<Integer> arr=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            arr.add(a[i]);
        }
        Collections.sort(arr,(x,y)->Math.abs(x-tar)-Math.abs(y-tar));
        for(int i=0;i<arr.size();i++)
        {
            a[i]=arr.get(i);
        }
        for(int i:a)
        {
            System.out.print(i+" ");
        }
    }
}
