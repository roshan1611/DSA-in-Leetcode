class Solution 
{
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) 
    {
        boolean[] fl=new boolean[101];
        List<Integer> ans=new ArrayList<>();

        for(int x:bulbs)
        {
            fl[x]=!fl[x];
        }

        for(int i=1;i<=100;i++)
        {
            if(fl[i])
            {
                ans.add(i);
            }
        }
        return ans;
    }
}