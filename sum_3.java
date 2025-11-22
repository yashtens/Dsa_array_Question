package Array_;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class sum_3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.print("=>");
            a[i]=sc.nextInt();
        }
        System.out.println(sum3(a));
    }
    public static List<List<Integer>> sum3(int[] a)
    {
        List<List<Integer>> arr=new ArrayList<>();
        Arrays.sort(a);
        int n=a.length;
        for(int i=0;i<n;i++)
        {
            int fixed_index=a[i];
            int j=i+1;
            int k=n-1;
            int target=-fixed_index;
            while(j<k)
            {
                int sum=a[j]+a[k];
                if(sum==target)
                {
                    List<Integer> row=new ArrayList<>();
                    row.add(i);
                    row.add(j);
                    row.add(k);
                    arr.add(new ArrayList<>(row));
                }
                else if (sum> target){
                    k--;
                }
                else {
                    j++;
                }
            }
        }
        return arr;
    }
}
