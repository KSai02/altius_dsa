import java.util.Scanner;
class Solution {
    static int g_max=0;
    private int helper(int nums[],int i,int max)
    {
        if(i>=nums.length)
        {
            g_max=Math.max(g_max,max);
            return g_max;
        }
        helper(nums,i+1,max);
        helper(nums,i+2,max+nums[i]);
        return g_max;
    }
    public int rob(int[] nums) {
        return helper(nums,0,0);
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        Solution sol=new Solution();
        System.out.println(sol.rob(arr));
        sc.close();
    }
}