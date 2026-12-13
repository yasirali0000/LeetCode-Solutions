class Solution {
    public int[] twoSum(int[] arr, int tar) {
        int n = arr.length;
        int[] ans = new int[2];
        int i=0,j=n-1;
        while(i<j) {
            if((arr[i]+arr[j]) == tar) {
                ans[0] = i+1;
                ans[1] = j+1;
                return ans;
            }else if((arr[i]+arr[j])<tar) i++;
            else j--;
        }
        return ans;
    }
}