class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int maxArea = 0;
        int left = 0;
        int right = n-1;

        while(left < right){
            int width = right - left;
            int area = width * Math.min(height[left], height[right]);
            if(area > maxArea){
                maxArea = area;
            } 
            if(height[left] < height[right]){
                left++;
            } else {
                right--;
            }
        }
        return maxArea;
    }
}