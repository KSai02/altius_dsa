import java.util.Scanner;
class Solution {
    public int search(int[] nums, int target) {
        int n=nums.length;
        int l=0;
        int r=n-1;
        while(l<=r)
        {
            int mid=l+(r-l)/2;
            if(nums[mid]==target)
            {
                return mid;
            }
            if(nums[mid]>target)
            {
                if(mid+1<nums.length && mid-1>0 && nums[mid]>nums[mid+1] && nums[mid]>nums[mid-1])
                {
                    l=mid+1;
                }
                {
                    r=mid-1;
                }
            }
            else if (nums[mid]<target){
                if(mid+1<nums.length && mid-1>0 && nums[mid]>nums[mid+1] && nums[mid]>nums[mid-1])
                {
                    l=mid+1;
                }
                else 
                {
                    r=mid-1;
                }
            }
        }
        return -1;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<n;i++)
        {
            nums[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        Solution sol=new Solution();

        System.out.println(sol.search(nums,target));
        sc.close();
    }
}
//nums = [4,5,6,7,0,1,2], target = 0