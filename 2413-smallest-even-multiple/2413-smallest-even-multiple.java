class Solution {
    public int smallestEvenMultiple(int n) {
       int k=n/2;
       int res;
        if(n%2==0){
        res=2*k;
        }
        else{
         res=2*n;
        }
         return res;
    }
}