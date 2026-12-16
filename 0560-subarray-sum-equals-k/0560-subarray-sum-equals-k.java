class Solution {
    public int subarraySum(int[] nums, int k) {
        int prefix[] = new int[nums.length];
        prefix[0] = nums[0];

        for(int i=1; i<prefix.length; i++) {
            prefix[i] = prefix[i-1] + nums[i];
        }
        int count = 0;
        for(int i=0; i<nums.length; i++) {
            int start = i;
            int sum = 0;
            for(int j=i; j<nums.length; j++) {
                int end = j;

                int currSum = start == 0 ? prefix[end] : prefix[end] - prefix[start-1]; 
                    if(currSum == k) {
                        count++;
                    }
                }
            }
            return count;
        }
        
    
}