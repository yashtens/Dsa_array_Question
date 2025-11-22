package Array_;

import java.util.ArrayList;
import java.util.Scanner;

public class missing_and_repeating {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.println("=>");
            a[i]=sc.nextInt();
        }
        missing_and_dublicate(a);
    }
    public static void missing_and_dublicate(int a[])
    {
        int n=a.length;
        ArrayList<Integer> arr=new ArrayList<>();
        int fre[]=new int[n+1];
        for(int i=0;i<n;i++)
        {
            fre[a[i]]++;
        }
        int miss=-1;
        for(int i=0;i<fre.length;i++)
        {
            if(fre[i]==0)
            {
                miss=i;
            }
        }
        arr.add(miss);
        System.out.println(arr);
    }
}
