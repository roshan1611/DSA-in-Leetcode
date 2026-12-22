class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        d={}
        for i in range(len(nums)):
            mis=target-nums[i]
            if mis in d:
                return [d[mis],i]
            else:
                d[nums[i]]=i
        return [-1,-1]