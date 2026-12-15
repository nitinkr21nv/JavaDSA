class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        HashSet<ArrayList<Integer>> result = new HashSet<>();

        for(int i=0; i<nums.length-2; i++) {
            HashSet<Integer> seen = new HashSet<>();
            for(int j=i+1; j<nums.length; j++) {
                int end = -(nums[i] + nums[j]);

                if(seen.contains(end)) {
                    ArrayList<Integer> triplet = new ArrayList<>();
                    triplet.add(nums[i]);
                    triplet.add(nums[j]);
                    triplet.add(end);

                    Collections.sort(triplet);

                    result.add(triplet);
                }

                seen.add(nums[j]);

            }
        }

        return new ArrayList<>(result);
    }
}