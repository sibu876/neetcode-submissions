class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int len = 0;
        int[] count = new int[256];
        int left = 0;
        for(int right=0;right<n;right++){
            char ch = s.charAt(right);

            while(count[ch] == 1 ){
                  char curr = s.charAt(left);
                  count[curr ]--;
                  left++;
            }
            count[ch]++;
            len = Math.max(len, right - left + 1);
        }

        return len;
    }
}
