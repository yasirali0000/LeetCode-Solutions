class Solution {
    // public boolean containsDuplicate(int[] nums) {
    //     int n = nums.length;
    //     Arrays.sort(nums);
    //     for (int i = 0; i < n-1; i++) {
    //         if (nums[i] == nums[i+1])
    //             return true;
    //     }
    //     return false;
    // }

    public boolean containsDuplicate(int[] nums) {
        int n = nums.length;
        HashSet<Integer> h = new HashSet<>();
        h.add(nums[0]);
        for(int i=1;i<n;i++) {
            if(h.contains(nums[i])) return true;
            h.add(nums[i]);
        }
        return false;
    }
}