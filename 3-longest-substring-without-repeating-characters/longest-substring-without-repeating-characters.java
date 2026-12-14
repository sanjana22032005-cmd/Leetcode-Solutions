class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        int len=Integer.MIN_VALUE;
        int left=0;
        HashSet<Character> set=new HashSet<>();
        for(int right=0;right<n;right++){
           char ch=s.charAt(right);
           while(set.contains(ch)){
              set.remove(s.charAt(left));
              left++;
           }
           set.add(ch);
           len=Math.max(len,right-left+1);
        }
        if(len==Integer.MIN_VALUE){
            return 0;
        }
        else{
            return len;
        }
    }
}