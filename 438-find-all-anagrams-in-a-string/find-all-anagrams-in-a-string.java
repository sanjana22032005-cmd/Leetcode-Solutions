class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans=new ArrayList<>();
        int n=s.length(),k=p.length();
        if(k>n) return ans;
        int[] need=new int[26];
        int[] window=new int[26];
        for(int i=0;i<k;i++){
            need[p.charAt(i)-'a']++;
        }
        for(int i=0;i<n;i++){
            window[s.charAt(i)-'a']++;
            if(i>=k)
                window[s.charAt(i-k)-'a']--;
            if(i>=k-1 && Arrays.equals(need,window))
                ans.add(i-k+1);
        }
        return ans;
    }
}