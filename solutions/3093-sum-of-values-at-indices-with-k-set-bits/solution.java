class Solution {
    private int bitCount(int k){
        int b=0;
        while(k>0){
          b+=k%2;
          k/=2;
        }
        return b;
    }
    public int sumIndicesWithKSetBits(List<Integer> nums, int k) {
        int count=0;
        for(int i=0;i<nums.size();i++){
            if(bitCount(i)==k){
               count+=nums.get(i);
            }
        }
        return count;
    }
}
