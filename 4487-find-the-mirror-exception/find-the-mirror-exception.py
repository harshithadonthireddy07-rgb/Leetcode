class Solution:
    def findMirrorException(self, nums: list[int]) -> int:
        for i in nums:
            num=str(i)
            num=num[::-1]
            if int(num) not in  nums:
                return i
        return -1

        