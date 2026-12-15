class Solution {
    public int maxArea(int[] heights) {
        int left =0;
        int right = heights.length -1;
        int maxArea =0;
        
        while(left < right){
            //calculate width
            int width = right - left;
            //find minimum height
            int height=Math.min(heights[left],heights[right]);
            //calculate area
            int area = width*height;
            //update maxArea
            maxArea = Math.max(maxArea,area);
            // move shorter pointer
            if(heights[left] < heights[right]){
                left++;
            } else{
                right--;
            }
        }
        return maxArea;

    }
}
