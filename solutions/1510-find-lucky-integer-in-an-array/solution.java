class Solution {
    public int findLucky(int[] arr) {
        int []a=new int[500];
        for(int i=0;i<arr.length;i++){
            a[arr[i]-1]++;
        }
        int luck=-1;
        for(int i=0;i<arr.length;i++){
            if(a[arr[i]-1]==arr[i] && luck<arr[i]){
                luck=arr[i];
            }
        }
        return luck;
    }
}
