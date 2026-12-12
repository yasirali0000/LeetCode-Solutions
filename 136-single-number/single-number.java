class Solution {
    // public int singleNumber(int[] nums) {
    //     int n = nums.length;
    //     HashSet<Integer> set = new HashSet<>();
    //     set.add(nums[0]);
    //     for(int i= 1;i<n;i++) {
    //         if(set.contains(nums[i])) set.remove(nums[i]);
    //         else set.add(nums[i]);
    //     }
    //     for(int x : set)
    //         return x;
    //     return -1;
    // }

    public int singleNumber(int[] nums) {
        int n = nums.length;
        int ans = 0;
        for(int i=0;i<n;i++) {
            ans = ans^nums[i];
        }
        return ans;
    }
}