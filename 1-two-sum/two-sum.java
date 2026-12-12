class Solution {
    // public int[] twoSum(int[] arr, int target) {
    //     int n = arr.length;
    //     int[] ans = new int[2];
    //     for(int i=0;i<n;i++) {
    //         for(int j=i+1;j<n;j++) {
    //             if(arr[i]+arr[j]==target) {
    //                 ans[0] = i;
    //                 ans[1] = j;
    //                 return ans;
    //             }
    //         }
    //     }
    //     return ans;
    // }

    public int[] twoSum(int[] arr, int target) {
        int n = arr.length;
        int[] ans = new int[2];
        HashMap<Integer,Integer> h = new HashMap<>();
        h.put(arr[0],0);
        for(int i=1;i<n;i++) {
            int rem = target - arr[i];
            if(h.containsKey(rem)) {
                ans[0] = h.get(rem);
                ans[1] = i;
            } else {
                h.put(arr[i],i);
            }
        }
        return ans;
    }
}