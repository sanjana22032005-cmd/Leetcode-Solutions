class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
        int ans=0;
        int left=0;
        int maxfreq=0;
        int[] freq=new int[26];
        for(int right=0;right<n;right++){
            int ch=s.charAt(right)-'A';
            freq[ch]++;
            maxfreq=Math.max(maxfreq,freq[ch]);
            while((right-left+1)-maxfreq>k){
                int c=s.charAt(left)-'A';
                freq[c]--;
                left++;
            }
            ans=Math.max(ans,right-left+1);
        }
        return ans;
    }
}