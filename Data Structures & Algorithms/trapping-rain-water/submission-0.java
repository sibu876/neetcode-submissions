class Solution {
    public int trap(int[] height) {
        int totalwater = 0;
        int start = 0;
        int end = height.length-1;

        int maxstart = 0;
        int maxend = 0;
        while(start < end ){
            if(height[start]    <= height[end]){
                if(height[start] >= maxstart){
                    maxstart = height[start];
                }else{
                    totalwater += maxstart - height[start];
                }

                start++;
            }else{
                if(height[end] >= maxend){
                    maxend = height[end];
                }else{
                    totalwater += maxend - height[end];
                }
                end--;
            }
        }

        return totalwater;
    }
}
