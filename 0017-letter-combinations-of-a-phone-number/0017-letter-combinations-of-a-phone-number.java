class Solution {
   private static final String[] MAP = {
        "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };
    private void solution(String digits,int indx,StringBuilder help, ArrayList<String> ans){
     if(indx==digits.length()){
        ans.add(help.toString());
        return;
     }
     String current=MAP[digits.charAt(indx)-'0'];
     for(char ch:current.toCharArray()){
        help.append(ch);
     solution(digits,indx+1,help,ans);
        help.deleteCharAt(help.length()-1);
     }
    }
    public List<String> letterCombinations(String digits) {
     ArrayList<String> ans=new ArrayList<>();
     solution(digits,0,new StringBuilder(),ans);
     return ans;
    }
}