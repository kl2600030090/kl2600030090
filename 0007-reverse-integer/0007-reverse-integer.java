class Solution {
    public int reverse(int x) {
        return reversehelper(x,0);    
    }
    private int reversehelper(int x, int rev){
        if(x==0){
            return rev;
        }
            int digits = x % 10;
            if(rev > Integer.MAX_VALUE / 10 || (rev == Integer.MAX_VALUE / 10 && digits > 7)){
                return 0;
            }
             if(rev < Integer.MIN_VALUE / 10 || (rev == Integer.MAX_VALUE / 10 && digits < -8)){
                return 0;
            }
            int nextRev = rev*10 + digits;
            

        return reversehelper( x / 10 , nextRev);

    }
}