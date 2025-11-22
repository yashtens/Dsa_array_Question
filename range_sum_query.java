package Array_;

public class range_sum_query {
    public static void main(String[] args) {

    }
        int prefix[];
        public void NumArray(int[] nums) {
            int n=nums.length;
            prefix=new int[n];
            int index=0;
            int sum=0;
            for(int i=0;i<n;i++)
            {
                sum+=nums[i];
                prefix[index++]=sum;
            }
        }

        public int sumRange(int left, int right) {
            if(left == 0)
            {
                return prefix[right];

            }
            else{
                return prefix[right]-prefix[left-1];
            }
        }
    }

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */

