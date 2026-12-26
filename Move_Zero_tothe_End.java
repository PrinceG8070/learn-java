public class Move_Zero_tothe_End {
    public static void main(String[] a)
    {
        int[] nums={0,1,2,0,1};
        // Write your solution here
        for(int i=0;i<nums.length;i++)
        {
            for(int j=i+1;j<nums.length;j++)
            {
                if(nums[i]!=nums[j] && nums[i]!=0 )
                {
                    int temp=nums[i];
                    nums[i]=nums[j];
                    nums[j]=temp;
                }
            }
        }
        for(int n:nums)
        {
        System.out.println(n);
        }
    }
}

