class Solution {
    public boolean isPalindrome(int x) {
       int temp =x;
       int n=0;
       if (temp<0)
       {
        return false;
       }
       while(temp>0)
       {
       n= n * 10 +temp%10;
       temp/=10;
        }
        if (n==x)
        {
            return true ;
        }
        else
        {
            return false;
        }
    }
}