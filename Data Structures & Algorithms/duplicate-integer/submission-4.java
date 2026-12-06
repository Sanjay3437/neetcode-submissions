class Solution {
    public boolean hasDuplicate(int[] nums) {
      
      int len = nums.length;

      HashSet<Integer> seen = new HashSet<>(); 

      for (int i=0; i<len; i++){
        if (seen.contains(nums[i])){
            return true ;
        }
          seen.add(nums[i]);
    
      } return false;
    }
}