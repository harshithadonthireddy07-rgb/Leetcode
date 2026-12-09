class Solution(object):
    def minMoves(self, nums):
       maximum=max(nums)
       count=0
       while True:
        changed = False

        for i in range(len(nums)):
            if nums[i] < maximum:
                nums[i] += 1
                count += 1
                changed = True

        if not changed:
            return count
        maximum=max(nums)

            
        