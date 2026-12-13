class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int [] output = new int[n];
        int leftProduct = 1;
        int rightProduct =1;

        for(int i=0; i<n; i++){
            output[i] = leftProduct;
            leftProduct *= nums[i];

        }

        for(int j= n-1; j>=0; j--){
            output[j] *= rightProduct;
            rightProduct *= nums[j];
        }
        return output;
    }
    
}  
