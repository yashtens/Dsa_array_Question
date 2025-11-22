package Array_;

import java.util.Scanner;

public class even_odd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Size of the Array:");
        int n= sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.print("=>"+" ");
            a[i]= sc.nextInt();
        }
        int counteven=0;
        int countodd=0;
        for(int i=0;i<n;i++)
        {
            if(a[i]%2==0)
            {
                counteven++;

            }
            else
            {
                countodd++;
            }
        }
        int index=0;
        int b[]=new int[counteven];
        if(counteven>0)
        {

            for(int i=0;i<n;i++)
            {

                if(a[i]%2==0)
                {
                    b[index]=a[i];
                    index++;
                }
            }
        }
        int index1=0;
        int c[]=new int[countodd];
        if(countodd>0)
        {

            for(int i=0;i<n;i++)
            {

                if(a[i]%2==1)
                {
                    c[index1]=a[i];
                    index1++;
                }
            }
        }

        for(int i=0;i<counteven;i++)
        {
            System.out.print(b[i]+" ");
        }
        System.out.println();
        for(int j=0;j<countodd;j++)
        {
            System.out.print(c[j]+" ");
        }
    }
}
