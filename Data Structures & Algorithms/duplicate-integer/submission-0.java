class Solution {
    public boolean hasDuplicate(int[] nums) {
      
    //     for(int i =0; i< nums.length; i++) {
    //        for (int j = i+1; j< nums.length; j++) {
    //         if(nums[i] == nums[j]) {
    //             return true;
    //         }
    //        } 
    //     }
    //     return false;
    // } // Time Complexity : O(n^2) n X n (outer loop, inner loop)
    // Extra Space Complexity : O(1) 

   Set<Integer> seen = new HashSet<>();
   for(int n : nums) {
    if(!seen.add(n)) {
       return true;
    }
   }
   return false;
    } // Time complexity : O(n)
      // Extra sapce complexity : O(n)
}