class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int left = 0;
        int[] countchar = new int[26];
         int maxfreq = 0;
         int ans = 0;
         
        for(int right=0;right<n;right++){
          char ch = s.charAt(right);
          countchar[ch - 'A']++;
          maxfreq = Math.max(maxfreq, countchar[ch -'A']);

          while((right - left + 1) - maxfreq > k){

            char curr = s.charAt(left);
            countchar[curr -'A']--;
            left++;

          }
          ans = Math.max(ans, right - left + 1);
        }
        return ans;
    }
}
