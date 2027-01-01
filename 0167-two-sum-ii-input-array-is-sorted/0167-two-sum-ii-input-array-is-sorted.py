class Solution:
    def twoSum(self, numbers: list[int], target: int) -> list[int]:
        left=0
        right=len(numbers)-1

        while left<right:
            sum=numbers[left]+numbers[right]

            if sum==target:
                return [left+1,right+1]#1-indexed array
            elif sum<target:
                left+=1
            else:
                right-=1

            

