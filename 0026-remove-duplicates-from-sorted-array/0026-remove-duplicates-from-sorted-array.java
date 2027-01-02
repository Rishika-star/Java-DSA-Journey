class Solution {
    public int removeDuplicates(int[] nums) {
         int officer=0;
         int cm=1;
         int unique=1;

         while(cm<nums.length){
            if(nums[cm]==nums[cm-1]){
                cm++;
                continue;
            }
            nums[officer+1]=nums[cm];
            officer++;
            cm++;
            unique++;
         }
         return unique;
    }
  
}
/*nums[0] nums[1] ki jgh 0 and 1 likha Kyunki officer aur cm variables hain jo array ke indexes store karte hain, array ke elements nahi. */

/*
 continue current loop iteration ko wahi stop karke next iteration par bhej deta hai.
Matlab neeche wala unique element ka code execute nahi hoga.
 */
 /*
 TC-O(n)
 SC-O(1)
  */