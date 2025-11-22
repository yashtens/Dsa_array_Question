package Array_;

import java.util.Scanner;

public class array_at_specific_position {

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
        System.out.println("Enter the Position of array to insert:");
        int p=s.nextInt();
        System.out.println("Enter the Item to insert:");
        int item=s.nextInt();
        int anser[]=new int[n+1];

        int i=0;
        int j=0;
        while(i<n+1)
        {
            if(i==p)
            {
                anser[i]=item;
            }
            else {
                anser[i]=a[j];
                j++;
            }
            i++;
        }
        for(int k=0;k<n+1;k++)
        {
            System.out.print(anser[k]+" ");
        }

    }
}
