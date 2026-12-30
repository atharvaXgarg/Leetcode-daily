class Solution {
    public int maximizeExpressionOfThree(int[] arr) {
        int max=arr[0];
        int min=arr[0];
        int max2=-100;
        for(int i=1;i<arr.length;i++){
            if(arr[i]>=max){
                max2=max;
                max=arr[i];
            }
            else if(arr[i]>max2){
                max2=arr[i];
            }
            if(arr[i]<min){
                min=arr[i];
            }
        }
        return max + max2 - min;
    }
}
