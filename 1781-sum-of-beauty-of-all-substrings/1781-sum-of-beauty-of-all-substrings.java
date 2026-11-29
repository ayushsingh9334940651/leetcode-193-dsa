class Solution {
    private int beautyvalue(int freq[]){
      int min=600;
      int max=0;
      for(int ele:freq){
        max=Math.max(ele,max);
        if(ele>0 && min!=1) min=Math.min(ele,min);
      }
      return max-min;
    }
    public int beautySum(String s) {
      int ans=0;
     for(int i=0;i<s.length();i++){
        int freq[]=new int[26];
        for(int j=i;j<s.length();j++){
          int indx=s.charAt(j)-'a';
          freq[indx]++;
          if(j-i>=2)  ans+=beautyvalue(freq);
        }
     }
     return ans;
    }
}