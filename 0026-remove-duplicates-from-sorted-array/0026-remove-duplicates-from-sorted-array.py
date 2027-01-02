class Solution:
    def removeDuplicates(self, nums: list[int]) -> int:
        officer=0
        cm=1
        unique=1
        while cm<len(nums):
            if nums[cm]==nums[cm-1]:
                cm+=1
                continue

            nums[officer+1]=nums[cm]
            officer+=1
            cm+=1    
            unique+=1
        return unique
