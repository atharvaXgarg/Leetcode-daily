class Solution {
    public int triangularSum(int[] nums) {
        if(nums.length==1){
            return nums[0];
        }

        ArrayList<Integer> al=new ArrayList<>();
        for(int n:nums){
            al.add(n);
        }
        while(al.size()!=1){
            for(int i=0;i<al.size()-1;i++){
                al.set(i,(al.get(i)+al.get(i+1))%10);
            }
            al.remove(al.size()-1);
        }
        return al.get(0);
    }
}
