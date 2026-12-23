
class Solution 
{
    public List<List<Integer>> subsets(int[] nums) 
    {
        int n=nums.length;
        List<List<Integer>> ar=new ArrayList<>();

        int len=1<<n;
        for(int x=0;x<len;x++)
        {
            List<Integer> sub=new ArrayList<>();
            for(int i=0;i<n;i++)
            {
                if((x &(1<<i))!=0)
                {
                    sub.add(nums[i]);
                }
            }

            ar.add(sub);
        }
        return ar;
    }
}
