class Solution {
    public int findComplement(int num) {
        int rev=0;
        int r;
        int ans=0;
        int i=0;
        while(num>0){
             r=num%2;
            r=r^1;
            ans=ans+(r*(int)Math.pow(2,i));
            i++;
            num=num/2;

        }
        return ans;
 
    }
}