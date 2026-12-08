class Solution:
    def hasSameDigits(self, s: str) -> bool:
        nums=[]
        for ch in s:
            nums.append(int(ch))
        new=[] 
        while len(nums)>2:
            new=[]
            for i in range(len(nums)-1):
                new.append((nums[i]+nums[i+1])%10)
            nums=new
        return nums[0]==nums[1]

    
        