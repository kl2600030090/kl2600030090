class Solution {
    private static final long MOD = 1_000_000_007L;
    public int countGoodNumbers(long n) {
        long even_count = (n+1)/2;
        long odd_count = (n/2);
        long even_ways= modPow(5L,even_count,MOD);
        long odd_ways = modPow(4L,odd_count,MOD);
        return(int)((even_ways * odd_ways ) % MOD);        
    }
    private long modPow(long base,long exp, long mod){
        long result = 1L;
        base %= mod;
        while (exp > 0){
            if((exp & 1L) == 1L){
                result = (result * base)%mod;

            }
            base = (base*base) % mod;
            exp  >>= 1;
        }
        return result;

    }
}