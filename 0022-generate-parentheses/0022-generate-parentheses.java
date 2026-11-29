class Solution {
  private void generatepr(String strb,ArrayList<String> ans,int open,int close,int n){
    if(open==n && close==n ){
        ans.add(strb);
        return;
    }
    if(open<n){
      generatepr(strb+'(',ans,open+1,close,n);
    }
    if(open>close){
      generatepr(strb+')',ans,open,close+1,n);
      
    }
  }
    public List<String> generateParenthesis(int n) {
        ArrayList<String> ans=new ArrayList<>();
        generatepr("",ans,0,0,n);
        return ans;
    }
}