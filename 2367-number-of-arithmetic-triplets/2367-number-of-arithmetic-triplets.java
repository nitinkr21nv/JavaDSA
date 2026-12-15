class Solution {
    public int arithmeticTriplets(int[] nums, int diff) {
        HashSet<ArrayList<Integer>> ans = new HashSet<>();

        for(int i=0; i<nums.length-2; i++) {
            for(int j=i+1; j<nums.length-1; j++) {
                for(int k=j+1; k<nums.length; k++) {
                    if(nums[j] - nums[i] == diff && nums[k] - nums[j] == diff) {
                        ArrayList<Integer> list = new ArrayList<>();
                        list.add(i);
                        list.add(j);
                        list.add(k);


                        Collections.sort(list);

                        ans.add(list);
                    }
                }
            }


            
        }
        return ans.size();
    }
}