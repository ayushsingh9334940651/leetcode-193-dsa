class Solution {
   private void generatepr(StringBuilder strb,ArrayList<String> ans,int open,int close,int n){
    if(open==n && close==n ){
        ans.add(strb.toString());
        return;
    }
    if(open<n){
      generatepr(strb.append('('),ans,open+1,close,n);
      strb.deleteCharAt(strb.length()-1);
    }
    if(open>close){
      generatepr(strb.append(')'),ans,open,close+1,n);
      strb.deleteCharAt(strb.length()-1);
    }
  }
    public List<String> generateParenthesis(int n) {
        ArrayList<String> ans=new ArrayList<>();
        generatepr(new StringBuilder(),ans,0,0,n);
        return ans;
    }
}