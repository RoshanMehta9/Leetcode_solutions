class Solution {
    public int totalMoney(int n) {
        int sum=0;int i=1;int k=0; int j=0;
   while(n>0){
    sum=sum+i+j;
    i++;
    k++;
    n--;
   if(k==7){
    k=0;
    j++;
    i=1;

}
   }
   return sum;
    }
}