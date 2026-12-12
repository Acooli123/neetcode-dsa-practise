class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        if(n == 0)  return 0;

        Arrays.sort(nums);

        int longest = 1;
        int current = 1;

        for(int i=1; i<n; i++){
            if(nums[i-1] == nums[i] - 1){
                current++;
            }else if(nums[i-1] == nums[i]){
                continue;
            }else{
                current = 1;
            }

            longest = Math.max(longest, current);
        }

        return longest;
    }
}
