package Array_;

import java.util.HashMap;
import java.util.Scanner;

public class first_reapted_element {

        public static int firstRepeated(int[] a) {
            // code here
            int n=a.length;
            HashMap<Integer,Integer> map=new HashMap<>();
            for(int i=0;i<n;i++)
            {
                map.put(a[i],map.getOrDefault(a[i],0)+1);
            }
            for(int i=0;i<n;i++)
            {
                if(map.containsKey(a[i]) && map.get(a[i])>1)
                {
                    return i+1;
                }
            }
            return -1;
        }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.println("=>");
            a[i]=sc.nextInt();
        }
        System.out.println(firstRepeated(a));

    }
}
