class Solution {
    public boolean isAnagram(String s, String t) {
         if((s.length()) != (t.length())) {
            return false;
         }
         int[] counts = new int[26]; // -> every counts have "0"

         for(int i=0; i<s.length(); i++) { //-> O(n) 
            counts[s.charAt(i) - 'a']++;
            counts[t.charAt(i) - 'a']--;
         }

         for(int count : counts) { //-> O(1) fixed
            if(count != 0) {
                return false;
            }
         }
        return true;
    } // Time Complexity: O(n) = O(n) + O(1)
      // Space Complexity: O(1) Because the size (26) does not grow when $n$ grows, this extra memory is $O(1)
}
