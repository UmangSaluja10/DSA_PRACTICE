class Solution {
    static final long MOD = 1000000007;
    public long power(long base, long exp){
        long ans = 1;
        while(exp>0){
            if(exp%2==1){
                ans = (ans*base)%MOD;
            }
            base = (base*base)%MOD;
            exp = exp/2;
        }
        return ans;
    }
    public int countValidStrings(int n, int k) {
        int x = Math.min(n,k);
        long a = power(26,x);
        long b = power(25,n-x);
        return (int)((a*b)%MOD);
    }
}