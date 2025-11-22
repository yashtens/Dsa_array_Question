package Array_;

import java.util.Arrays;
import java.util.Scanner;

public class merge_array_no_extra_space {
    // a=2,4,3,2
    //     i
    //b=10,7
    //     j
    //output  a=2,2,3,4 b=7,10
    public static void merge(int a[],int b[])
    {
        int i=a.length-1;
        int j=0;
        while(i>0 && j<b.length)
        {
            if(a[i]>b[j])
            {
                int temp=a[i];
                a[i]=b[j];
                b[j]=temp;
                i--;
                j++;
            }
        }
        Arrays.sort(a);
        Arrays.sort(b);
        for(int k:a)
        {
            System.out.print(k+" ");
        }
        for(int l:b)
        {
            System.out.print(l+" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the length of array a ");
        int n=sc.nextInt();
        System.out.println("Enter the length of array b ");
        int m=sc.nextInt();
        int a[]=new int[n];
        int b[]=new int[m];
        for(int i=0;i<n;i++)
        {
            System.out.print("=>"+" ");
            a[i]=sc.nextInt();

        }
        for(int j=0;j<m;j++)
        {
            System.out.print("=>"+" ");
            b[j]=sc.nextInt();
        }
        merge(a,b);
    }
}
