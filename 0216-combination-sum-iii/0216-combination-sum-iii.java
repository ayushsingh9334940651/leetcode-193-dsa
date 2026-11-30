class Solution {
    private void solution(int indx, ArrayList<List<Integer>> ans, ArrayList<Integer>help,int k,int n){
        if(n==0 && k==0){
            ans.add(new ArrayList(help));
            return;
        }
        if(0>n || k==0) return;
        for(int i=indx;i<=9;i++){
            help.add(i);
          solution(i+1,ans,help,k-1,n-i);
           help.remove(help.size()-1);
        }
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
       ArrayList<List<Integer>> ans=new ArrayList<>();
       solution(1,ans,new ArrayList<>(),k,n);
       return ans;
    }
}