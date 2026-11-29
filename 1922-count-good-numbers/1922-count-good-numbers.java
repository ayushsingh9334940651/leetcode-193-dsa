class Solution {
     private static final long MOD = 1000000007L;
    private long pow(int a,long b){
        if(b==0) return 1;
        long halfpow=pow(a,b/2) %MOD;
        long halfpowsq=halfpow*halfpow %MOD;
        if(b%2!=0) halfpowsq=a*halfpowsq %MOD;
        return halfpowsq;
    }
    public int countGoodNumbers(long n) {
        long even=pow(5,(n+1)/2);
        long odd=pow(4,n/2);
        return (int)((even*odd)%MOD);
    }
}