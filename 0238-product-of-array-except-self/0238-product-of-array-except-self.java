class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int arr[] = new int[n];
        for(int i = 0 , prefix = 1 ; i < n ; i++){
            arr[i] = prefix;
            prefix *= nums[i];
        }
        for(int i = n-1 , suffix = 1 ; i >= 0 ; i-- ){
            arr[i] *= suffix;
            suffix *= nums[i];
        }
        return arr;
    }
}