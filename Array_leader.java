package Array_;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class Array_leader {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            System.out.print("=>");
            a[i]=sc.nextInt();
        }
        System.out.println(leaders(a));
    }
    static ArrayList<Integer> leaders(int arr[]) {
        // code here
        ArrayList<Integer> a = new ArrayList<>();
        int max=arr[arr.length-1];
        for(int i=arr.length-1;i>=0;i--)
        {
            if(arr[i]>=max)
            {
                max=arr[i];
                a.add(arr[i]);
            }
        }
        Collections.reverse(a);
        return a;
    }
}
