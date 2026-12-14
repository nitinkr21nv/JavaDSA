class Solution {
    public boolean isCovered(int[][] ranges, int left, int right) {
        for(int i=left; i<=right; i++) {
            boolean found = false;

            for(int j=0; j<ranges.length; j++) {
                if(i >= ranges[j][0] && ranges[j][1] >= i) {
                    found = true;
                    break;
                }
            }

            if(found == false) {
                return false;
            }
        }
        return true;
    }
}