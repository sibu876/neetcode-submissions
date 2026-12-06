class Solution {
    public int maxArea(int[] heights) {
        int area = 0;
        int start = 0;
        int end = heights.length-1;

        int maxstart = 0;
        int maxend = 0;
       
       while(start < end){
            maxstart = Math.max(maxstart, heights[start]);
            maxend = Math.max(maxend, heights[end]);

            int min = Math.min(maxstart, maxend);

            
            area = Math.max(area, min * (end - start) );
            if(  maxstart > maxend){
                end--;
            }else{
                start++;
            }
       }
       return area;
    }
}
