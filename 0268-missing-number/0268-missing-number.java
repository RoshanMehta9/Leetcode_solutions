import java.util.HashMap;
class Solution {
    public int missingNumber(int[] nums) {
        HashMap<Integer,Integer> f= new HashMap<>();
    for(int i=0;i<nums.length;i++){
        f.put(nums[i],f.getOrDefault(nums[i],0)+1);

    }
    for(int i=0;i<=nums.length;i++){
        if(!f.containsKey(i)){
        return i;
        }
    }
    return -1;
    }

}